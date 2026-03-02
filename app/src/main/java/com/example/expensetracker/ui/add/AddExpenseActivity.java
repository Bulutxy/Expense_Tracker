package com.example.expensetracker.ui.add;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.expensetracker.R;
import com.example.expensetracker.data.entity.Expense;
import com.example.expensetracker.ui.main.MainActivity;
import com.example.expensetracker.viewmodel.ExpenseViewModel;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {

    private ExpenseViewModel expenseViewModel;

    private TextInputEditText etAmount, etCategory, etNote;
    private RadioGroup rgType;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        etAmount = findViewById(R.id.etAmount);
        etCategory = findViewById(R.id.etCategory);
        etNote = findViewById(R.id.etNote);
        rgType = findViewById(R.id.rgType);
        btnSave = findViewById(R.id.btnSave);

        expenseViewModel = new ViewModelProvider(this)
                .get(ExpenseViewModel.class);

        btnSave.setOnClickListener(v -> {
            saveExpense();
            startActivity(new Intent(AddExpenseActivity.this, MainActivity.class));
        });
    }

    private void saveExpense() {

        String amountStr = etAmount.getText().toString().trim();
        String category = etCategory.getText().toString().trim();

        if (amountStr.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Tutar ve kategori zorunlu", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rgType.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Gelir / Gider seçiniz", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRadio = findViewById(selectedId);
        String type = selectedRadio.getId() == R.id.rbIncome ? "income" : "expense";

        double amount = Double.parseDouble(amountStr);

        // Güncel tarih alıyoruz
        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        Expense expense = new Expense(amount, type, category, date);

        expenseViewModel.insert(expense);
        finish();
    }
}
