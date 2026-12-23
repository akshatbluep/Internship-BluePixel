package com.example.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    TextView tvBalance, tvIncome, tvExpense, tvEmpty;
    Button btnAddTransaction;
    RecyclerView rvTransactions;
    TransactionAdapter transactionAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML components with Java
        tvBalance = findViewById(R.id.tvBalance);
        tvIncome = findViewById(R.id.tvIncome);
        tvExpense = findViewById(R.id.tvExpense);
        btnAddTransaction = findViewById(R.id.btnAddTransaction);
        tvEmpty = findViewById(R.id.tvEmpty);
        rvTransactions = findViewById(R.id.rvTransactions);

        rvTransactions.setLayoutManager(
                new LinearLayoutManager(this)
        );

        transactionAdapter = new TransactionAdapter(TransactionStore.transactions, () -> {
            calculateTotals();
            if(TransactionStore.transactions.isEmpty())
                tvEmpty.setVisibility(LinearLayout.VISIBLE);
            else
                tvEmpty.setVisibility(LinearLayout.GONE);
        });

        rvTransactions.setAdapter(transactionAdapter);

        // Add Transaction button
        btnAddTransaction.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AddTransactionActivity.class
            );
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        calculateTotals();

        transactionAdapter.notifyDataSetChanged();

    }

    private void calculateTotals() {

        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : TransactionStore.transactions) {

            if (t.getType().equals("Income")) {
                totalIncome += t.getAmount();
            } else {
                totalExpense += t.getAmount();
            }
        }

        double balance = totalIncome - totalExpense;

        tvIncome.setText(String.format(
                Locale.getDefault(), "₹%.2f", totalIncome));

        tvExpense.setText(String.format(
                Locale.getDefault(), "₹%.2f", totalExpense));

        tvBalance.setText(String.format(
                Locale.getDefault(), "₹%.2f", balance));
    }
}
