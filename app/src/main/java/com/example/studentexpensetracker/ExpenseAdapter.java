package com.example.studentexpensetracker;

import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import android.database.Cursor;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    Cursor cursor;

    public ExpenseAdapter(Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        if(cursor.moveToPosition(position)) {
            holder.title.setText(cursor.getString(cursor.getColumnIndexOrThrow("title")));
            holder.category.setText(cursor.getString(cursor.getColumnIndexOrThrow("category")));
            holder.amount.setText(String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("amount"))));
        }
    }

    @Override
    public int getItemCount() {
        return cursor.getCount();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, category, amount;

        public ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.itemTitle);
            category = itemView.findViewById(R.id.itemCategory);
            amount = itemView.findViewById(R.id.itemAmount);
        }
    }
}
