package com.expense.expense_tracker.repository;

import com.expense.expense_tracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("SELECT SUM(e.amount) FROM Expense e")
    Double getTotalExpense();

    @Query("SELECT e.category.name, SUM(e.amount) FROM Expense e GROUP BY e.category.name")
    List<Object[]> getCategoryWiseTotals();
}