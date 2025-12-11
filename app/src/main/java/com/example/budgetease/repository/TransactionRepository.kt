package com.example.budgetease.repository

import android.content.Context
import com.example.budgetease.data.AppDatabase
import com.example.budgetease.model.Transaction
import kotlinx.coroutines.flow.Flow

class TransactionRepository(context: Context) {
    // Transaction DAO
    private val dao = AppDatabase.getDatabase(context).transactionDao()

    // Fetch all transactions
    fun getAllTransactions(): Flow<List<Transaction>> = dao.getAllTransactions()

    // Insert transaction
    suspend fun insert(transaction: Transaction): Long = dao.insert(transaction)
}