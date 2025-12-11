package com.example.budgetease.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Exchange Rates Entity
@Entity(tableName = "exchange_rates")
data class ExchangeRate(
    @PrimaryKey val base: String,
    val ratesJson: String,
    val timestamp: Long
)