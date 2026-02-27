package com.thedone.expensetracker.domain.repo

import com.thedone.expensetracker.domain.model.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {

    fun getExpenses(): Flow<List<Expense>>

    suspend fun insertExpense(expense: Expense)
}