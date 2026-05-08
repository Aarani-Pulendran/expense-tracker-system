package com.expense.expense_tracker.service;
import com.expense.expense_tracker.entity.Category;
import com.expense.expense_tracker.repository.CategoryRepository;
import com.expense.expense_tracker.entity.Expense;
import com.expense.expense_tracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          CategoryRepository categoryRepository) {

        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
    }

    public Expense saveExpense(Expense expense) {

        Long categoryId = expense.getCategory().getId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        expense.setCategory(category);

        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }
    public Expense updateExpense(Long id, Expense updatedExpense) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        expense.setTitle(updatedExpense.getTitle());
        expense.setAmount(updatedExpense.getAmount());
        expense.setDate(updatedExpense.getDate());
        Long categoryId = updatedExpense.getCategory().getId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        expense.setCategory(category);

        return expenseRepository.save(expense);
    }

    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    public Double getTotalExpense() {
        return expenseRepository.getTotalExpense();
    }

    public Map<String, Double> getCategoryWiseTotals() {

        List<Object[]> results = expenseRepository.getCategoryWiseTotals();

        Map<String, Double> map = new HashMap<>();

        for (Object[] row : results) {
            map.put((String) row[0], (Double) row[1]);
        }

        return map;
    }
}