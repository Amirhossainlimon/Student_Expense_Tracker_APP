package com.example.studentexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    DBHelper db;
    RecyclerView rv;
    Button deleteBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        rv = findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Floating Action Button - Add Expense
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v ->
                startActivity(new Intent(this, AddExpenseActivity.class))
        );

        // Floating Action Button - Report / Charts
        FloatingActionButton reportFab = findViewById(R.id.reportFab);
        reportFab.setOnClickListener(v ->
                startActivity(new Intent(this, ReportActivity.class))
        );

        // Delete All Button
        deleteBtn = findViewById(R.id.deleteBtn);
        deleteBtn.setOnClickListener(v -> {
            db.deleteAll(); // Delete all expenses
            Toast.makeText(this, "All expenses deleted", Toast.LENGTH_SHORT).show();

            // Refresh RecyclerView
            rv.setAdapter(new ExpenseAdapter(db.getAll()));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Load RecyclerView with current expenses
        rv.setAdapter(new ExpenseAdapter(db.getAll()));
    }
}
