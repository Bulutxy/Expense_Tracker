package com.example.expensetracker.ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.expensetracker.R;
import com.example.expensetracker.ui.add.AddExpenseActivity;
import com.example.expensetracker.viewmodel.ExpenseViewModel;

public class MainActivity extends AppCompatActivity {

    private ExpenseViewModel expenseViewModel;

    private Button btnAddExpense, btnView;

    private TextView tvIncome;
    private TextView tvExpense;
    private TextView tvBalance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvIncome = findViewById(R.id.tvIncome);
        tvExpense = findViewById(R.id.tvExpense);
        tvBalance = findViewById(R.id.tvBalance);
        btnAddExpense = findViewById(R.id.btnAddExpense);
        btnView = findViewById(R.id.btnView);

        expenseViewModel = new ViewModelProvider(this).get(ExpenseViewModel.class);

        observeTotals();

        btnAddExpense.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddExpenseActivity.class))
        );

        btnView.setOnClickListener(v -> {
            // TODO: btnView tıklayınca bir Activity açacak şekilde düzenle
            startActivity(new Intent(MainActivity.this, ExpenseListActivity.class));
        });

    }

    private void observeTotals() {
        expenseViewModel.getTotalIncome().observe(this, income -> {
            double incomeValue = income != null ? income : 0;
            tvIncome.setText("Gelir: " + incomeValue + " ₺");
            updateBalance();
        });

        expenseViewModel.getTotalExpense().observe(this, expense -> {
            double expenseValue = expense != null ? expense : 0;
            tvExpense.setText("Gider: " + expenseValue + " ₺");
            updateBalance();
        });
    }

    private void updateBalance() {
        double income = extractValue(tvIncome);
        double expense = extractValue(tvExpense);
        double balance = income - expense;
        tvBalance.setText("Bakiye: " + balance + " ₺");
    }

    private double extractValue(TextView textView) {
        try {
            return Double.parseDouble(
                    textView.getText().toString().replaceAll("[^0-9.]", "")
            );
        } catch (Exception e) {
            return 0;
        }
    }
}
