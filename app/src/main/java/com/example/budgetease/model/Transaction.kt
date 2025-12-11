package com.example.budgetease.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Transaction Entity
@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: String, // "Income" or "Expense"
    val category: String,
    val amount: Double,
    val date: String // yyyy-MM-dd
)