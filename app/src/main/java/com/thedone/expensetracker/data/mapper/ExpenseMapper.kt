package com.thedone.expensetracker.data.mapper

import com.thedone.expensetracker.data.local.ExpenseEntity
import com.thedone.expensetracker.domain.model.Expense

fun ExpenseEntity.toDomain(): Expense {
    return Expense(
        id = id,
        tile = tile,
        amount = amount,
        category = category,
        date = date,
    )
}