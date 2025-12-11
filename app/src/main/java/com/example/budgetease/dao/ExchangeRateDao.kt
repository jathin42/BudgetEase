package com.example.budgetease.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.budgetease.model.ExchangeRate

@Dao
interface ExchangeRateDao {
    // Insert or replace
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rate: ExchangeRate)

    // Get rate by base
    @Query("SELECT * FROM exchange_rates WHERE base = :base LIMIT 1")
    suspend fun getRateForBase(base: String): ExchangeRate?
}