package com.example.budgetease.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetease.model.Transaction
import com.example.budgetease.repository.TransactionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TransactionViewModel(private val repository: TransactionRepository) : ViewModel() {

    // Observe transactions
    val transactions: StateFlow<List<Transaction>> =
        repository.getAllTransactions().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addTransaction(transaction: Transaction, onResult: (Long) -> Unit) {
        viewModelScope.launch {
            // Insert transaction
            val insertedId = repository.insert(transaction)
            // Return inserted ID
            onResult(insertedId)
        }
    }
}