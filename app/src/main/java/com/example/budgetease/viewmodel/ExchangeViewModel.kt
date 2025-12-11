package com.example.budgetease.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetease.repository.ExchangeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExchangeViewModel(private val repository: ExchangeRepository) : ViewModel() {

    // Holds the exchange rates
    private val _rates = MutableStateFlow<Map<String, Double>>(emptyMap())

    // Public rates
    val rates: StateFlow<Map<String, Double>> = _rates.asStateFlow()

    // Loading & error states
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    /**
     * Fetch latest exchange rates.
     * @param base The base currency (e.g., "USD").
     * @param forceRefresh If true, ignores cached rates.
     */
    fun loadRates(base: String = "USD", forceRefresh: Boolean = false) {
        viewModelScope.launch {
            // Start loading
            _isLoading.value = true
            // Clear error
            _errorMessage.value = null
            try {
                // Fetch rates
                val result = repository.getRates(base, forceRefresh)
                _rates.value = result // Update rates
            } catch (e: Exception) {
                _rates.value = emptyMap() // Clear rates
                _errorMessage.value = "Failed to load rates: ${e.message}"
            } finally {
                _isLoading.value = false // Stop loading
            }
        }
    }
}