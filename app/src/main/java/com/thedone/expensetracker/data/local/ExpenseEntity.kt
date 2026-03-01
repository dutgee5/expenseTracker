package com.thedone.expensetracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    val tile: String,
    val amount: Double,
    val category: String,
    val date: String,
)
