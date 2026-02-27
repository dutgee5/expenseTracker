package com.thedone.expensetracker.domain.usecase

import com.thedone.expensetracker.domain.model.Expense
import com.thedone.expensetracker.domain.repo.ExpenseRepository

class InsertExpenseUseCase(
    private val repository: ExpenseRepository,
) {
    suspend operator fun invoke(expense: Expense) {
        repository.insertExpense(expense)
    }
}