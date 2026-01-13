package com.example.studentexpensetracker;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class ReportActivity extends AppCompatActivity {

    DBHelper db;
    PieChart mainPieChart;
    Button btnToggleView, btnExportPDF;
    boolean isShowingWeekly = true; // State tracker

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        db = new DBHelper(this);
        mainPieChart = findViewById(R.id.mainPieChart);
        btnToggleView = findViewById(R.id.btnToggleView);
        btnExportPDF = findViewById(R.id.btnExportPDF);

        // App open holei weekly chart dekhabe
        updateChart();

        // Button click-e Weekly/Monthly switch hobe
        btnToggleView.setOnClickListener(v -> {
            isShowingWeekly = !isShowingWeekly;
            updateChart();
        });

        btnExportPDF.setOnClickListener(v -> exportPDF());
    }

    private void updateChart() {
        ArrayList<PieEntry> entries = new ArrayList<>();
        String centerText;

        if (isShowingWeekly) {
            centerText = "Weekly Expenses";
            btnToggleView.setText("Switch to Monthly View");

            Calendar cal = Calendar.getInstance();
            String year = String.valueOf(cal.get(Calendar.YEAR));
            int week = cal.get(Calendar.WEEK_OF_YEAR) - 1;
            String weekStr = String.format(Locale.getDefault(), "%02d", week);

            Cursor cursor = db.getWeeklyData(year, weekStr);
            while (cursor.moveToNext()) {
                // cursor.getString(0) hocche Category, cursor.getInt(1) hocche Amount
                entries.add(new PieEntry(cursor.getInt(1), cursor.getString(0)));
            }
        } else {
            centerText = "Monthly Expenses";
            btnToggleView.setText("Switch to Weekly View");

            String yearMonth = new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(new Date());
            Cursor cursor = db.getMonthlyData(yearMonth);
            while (cursor.moveToNext()) {
                entries.add(new PieEntry(cursor.getInt(1), cursor.getString(0)));
            }
        }

        if (entries.isEmpty()) {
            mainPieChart.clear();
            mainPieChart.setNoDataText("No data available for this period.");
            Toast.makeText(this, "No data found!", Toast.LENGTH_SHORT).show();
            return;
        }

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(ColorTemplate.JOYFUL_COLORS); // Sundor color set
        dataSet.setValueTextSize(14f);
        dataSet.setSliceSpace(3f); // Slice gulor majhkane ektu faka rakhbe

        PieData data = new PieData(dataSet);
        mainPieChart.setData(data);
        mainPieChart.setCenterText(centerText); // Chart-er majhkane likha thakbe
        mainPieChart.setCenterTextSize(18f);
        mainPieChart.getDescription().setEnabled(false); // Faltu description text off
        mainPieChart.animateXY(800, 800); // Chart load hoyar somoy ghure ashbe
        mainPieChart.invalidate();
    }

    private void exportPDF() {
        StringBuilder data = new StringBuilder();
        Cursor cursor;

        if (isShowingWeekly) {
            data.append("REPORT: WEEKLY EXPENSES\n====================\n");
            Calendar cal = Calendar.getInstance();
            String year = String.valueOf(cal.get(Calendar.YEAR));
            int week = cal.get(Calendar.WEEK_OF_YEAR) - 1;
            String weekStr = String.format(Locale.getDefault(), "%02d", week);
            cursor = db.getWeeklyData(year, weekStr);
        } else {
            data.append("REPORT: MONTHLY EXPENSES\n====================\n");
            String yearMonth = new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(new Date());
            cursor = db.getMonthlyData(yearMonth);
        }

        while (cursor.moveToNext()) {
            data.append(cursor.getString(0)).append(": ").append(cursor.getInt(1)).append(" TK\n");
        }

        try {
            PDFHelper.export(this, data.toString());
            Toast.makeText(this, "PDF Exported!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}