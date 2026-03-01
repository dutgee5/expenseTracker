package com.thedone.expensetracker.domain.model

data class Expense(
    val id: Int,
    val tile: String,
    val amount: Double,
    val category: String,
    val date: String,
)