package com.example.studentexpensetracker;

public class Expense {
    public int id;
    public String title, category;
    public int amount;

    public Expense(int id, String title, String category, int amount) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
    }
}
