package com.example.budgetease.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.budgetease.repository.ExchangeRepository

class ExchangeViewModelFactory(
    // Repository instance
    private val repository: ExchangeRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExchangeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            // Create ExchangeViewModel
            return ExchangeViewModel(repository) as T
        }
        // Invalid ViewModel
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}