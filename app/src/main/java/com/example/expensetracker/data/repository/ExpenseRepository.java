package com.example.expensetracker.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.expensetracker.data.dao.ExpenseDao;
import com.example.expensetracker.data.database.AppDatabase;
import com.example.expensetracker.data.entity.Expense;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExpenseRepository {

    private final ExpenseDao expenseDao;
    private final LiveData<List<Expense>> allExpenses;
    private final LiveData<Double> totalIncome;
    private final LiveData<Double> totalExpense;

    private final ExecutorService executorService;

    public ExpenseRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        expenseDao = database.expenseDao();

        allExpenses = expenseDao.getAllExpenses();
        totalIncome = expenseDao.getTotalIncome();
        totalExpense = expenseDao.getTotalExpense();

        executorService = Executors.newSingleThreadExecutor();
    }

    // --- INSERT ---
    public void insert(Expense expense) {
        executorService.execute(() -> expenseDao.insertExpense(expense));
    }

    // --- GETTERS ---
    public LiveData<List<Expense>> getAllExpenses() {
        return allExpenses;
    }

    public LiveData<Double> getTotalIncome() {
        return totalIncome;
    }

    public LiveData<Double> getTotalExpense() {
        return totalExpense;
    }
}
