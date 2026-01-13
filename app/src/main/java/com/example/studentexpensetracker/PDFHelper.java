package com.example.studentexpensetracker;

import android.content.Context;
import android.widget.Toast;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;

public class PDFHelper {

    public static void export(Context context, String data) throws Exception {
        Document document = new Document();

        // Save PDF in app-specific folder
        File file = new File(context.getExternalFilesDir(null), "ExpenseReport.pdf");

        PdfWriter.getInstance(document, new FileOutputStream(file));
        document.open();
        document.add(new Paragraph(data));
        document.close();

        Toast.makeText(context, "PDF saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
    }
}
