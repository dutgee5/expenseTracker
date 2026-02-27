package com.thedone.expensetracker.domain.usecase

import com.thedone.expensetracker.domain.model.Expense
import com.thedone.expensetracker.domain.repo.ExpenseRepository
import kotlinx.coroutines.flow.Flow

class GetExpenseUseCase(
    private val repository: ExpenseRepository,
) {
    operator fun invoke(): Flow<List<Expense>> {
        return repository.getExpenses()
    }
}