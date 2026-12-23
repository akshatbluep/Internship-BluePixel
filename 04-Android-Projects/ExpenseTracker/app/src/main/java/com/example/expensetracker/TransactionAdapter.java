package com.example.expensetracker;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {
    private ArrayList<Transaction> transactionList;
    private Runnable onDeleteCallBack;

    public TransactionAdapter(ArrayList<Transaction> transactionList, Runnable onDeleteCallBack){
        this.transactionList = transactionList;
        this.onDeleteCallBack = onDeleteCallBack;
    }

    public TransactionAdapter(ArrayList<Transaction> transactionList){
        this.transactionList = transactionList;
    }

    public static class TransactionViewHolder extends RecyclerView.ViewHolder{

        TextView tvTitle, tvCategory, tvDate, tvAmount;
        Button btnDelete;

        public TransactionViewHolder(View itemview){
            super(itemview);

            tvTitle = itemview.findViewById(R.id.tvTitle);
            tvCategory = itemview.findViewById(R.id.tvCategory);
            tvDate = itemview.findViewById(R.id.tvDate);
            tvAmount = itemview.findViewById(R.id.tvAmount);
            btnDelete = itemview.findViewById(R.id.btnDelete);
        }
    }

//    Create a new row.
    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);

        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactionList.get(position);

        holder.tvTitle.setText(transaction.getTitle());
        holder.tvCategory.setText(transaction.getCategory());
        holder.tvDate.setText(transaction.getDate());

        String amount = String.format(
                Locale.getDefault(),
                "%.2f",
                transaction.getAmount()
        );

        if(transaction.getType().equals("Income")){
            holder.tvAmount.setText(("+ " + amount));
            holder.tvAmount.setTextColor(
                    android.graphics.Color.parseColor("#2E7D32"));
        } else {
            holder.tvAmount.setText(("- " + amount));
            holder.tvAmount.setTextColor(
                    android.graphics.Color.parseColor("#C62828"));
        }

        holder.btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Delete Transaction")
                    .setMessage("Are you sure you want to delete this transaction?")
                    .setPositiveButton("Delete", (dialog, which) -> {

                        int currentPosition = holder.getAdapterPosition();

                        if(currentPosition != RecyclerView.NO_POSITION){
                            transactionList.remove(currentPosition);
                            notifyItemRemoved(currentPosition);
                            notifyItemRangeChanged(currentPosition, transactionList.size() - currentPosition);

                            if (onDeleteCallBack != null){
                                onDeleteCallBack.run();
                            }

                            Toast.makeText(v.getContext(), "Transaction deleted", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

    }

    public int getItemCount(){
        return transactionList.size();
    }
}
