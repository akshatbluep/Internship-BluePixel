
package com.example.expensetracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddTransactionActivity extends AppCompatActivity {

    EditText etTitle, etAmount, etCategory;
    RadioGroup rgType;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        // Connect XML components
        etTitle = findViewById(R.id.etTitle);
        etAmount = findViewById(R.id.etAmount);
        etCategory = findViewById(R.id.etCategory);
        rgType = findViewById(R.id.rgType);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveTransaction());
    }

    private void saveTransaction() {

        String title = etTitle.getText().toString().trim();
        String amountText = etAmount.getText().toString().trim();
        String category = etCategory.getText().toString().trim();

        // Validate input
        if (title.isEmpty() || amountText.isEmpty()
                || category.isEmpty()) {

            Toast.makeText(this,
                    "Please fill all fields!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {

            double amount = Double.parseDouble(amountText);

            if (amount <= 0) {
                Toast.makeText(this,
                        "Amount must be greater than zero!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Get transaction type
            int selectedId = rgType.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this,
                        "Please select transaction type!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String type;

            if (selectedId == R.id.rbIncome) {
                type = "Income";
            } else {
                type = "Expense";
            }

            // Get current date
            String date = new SimpleDateFormat(
                    "dd-MM-yyyy",
                    Locale.getDefault()
            ).format(new Date());

            // Create transaction object
            int id = TransactionStore.transactions.size() + 1;

            Transaction transaction = new Transaction(
                    id,
                    title,
                    amount,
                    category,
                    type,
                    date
            );

            // Save transaction
            TransactionStore.transactions.add(transaction);

            Toast.makeText(this,
                    "Transaction Added Successfully!",
                    Toast.LENGTH_SHORT).show();

            finish();

        } catch (NumberFormatException e) {

            Toast.makeText(this,
                    "Please enter a valid amount!",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
