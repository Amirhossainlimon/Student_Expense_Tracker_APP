package com.example.studentexpensetracker;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class AddExpenseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_expense);

        EditText title = findViewById(R.id.titleEt);
        EditText category = findViewById(R.id.categoryEt);
        EditText amount = findViewById(R.id.amountEt);
        Button save = findViewById(R.id.saveBtn);

        DBHelper db = new DBHelper(this);

        save.setOnClickListener(v -> {
            if(!title.getText().toString().isEmpty() &&
                    !category.getText().toString().isEmpty() &&
                    !amount.getText().toString().isEmpty()) {

                db.addExpense(
                        title.getText().toString(),
                        category.getText().toString(),
                        Integer.parseInt(amount.getText().toString())
                );
                finish();
            } else {
                Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
            }
        });
    }
}
