package com.example.budgetease.dao

import androidx.room.*
import com.example.budgetease.model.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    // Fetch all transactions
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<Transaction>>

    // Insert transaction
    @Insert
    suspend fun insert(transaction: Transaction): Long
}