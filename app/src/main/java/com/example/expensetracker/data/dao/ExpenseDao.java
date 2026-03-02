package com.example.expensetracker.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.expensetracker.data.entity.Expense;

import java.util.List;

@Dao
public interface ExpenseDao {

    // Yeni harcama / gelir ekle
    @Insert
    void insertExpense(Expense expense);

    // Tüm harcamaları tarihe göre listele
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    LiveData<List<Expense>> getAllExpenses();

    // Toplam gelir
    @Query("SELECT IFNULL(SUM(amount), 0) FROM expenses WHERE type = 'income'")
    LiveData<Double> getTotalIncome();

    // Toplam gider
    @Query("SELECT IFNULL(SUM(amount), 0) FROM expenses WHERE type = 'expense'")
    LiveData<Double> getTotalExpense();
}
