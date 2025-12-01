package com.example.budgetease.repository

import android.content.Context
import com.example.budgetease.data.AppDatabase
import com.example.budgetease.data.Transaction
import kotlinx.coroutines.flow.Flow

class TransactionRepository(context: Context) {
    private val dao = AppDatabase.getDatabase(context).transactionDao()

    fun getAllTransactions(): Flow<List<Transaction>> = dao.getAllTransactions()
    suspend fun insert(transaction: Transaction) = dao.insert(transaction)
}
