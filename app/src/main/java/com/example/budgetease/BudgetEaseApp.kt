package com.example.budgetease

import androidx.compose.runtime.Composable
import com.example.budgetease.AppNavigation
import com.example.budgetease.repository.ExchangeRepository
import com.example.budgetease.repository.TransactionRepository

@Composable
fun BudgetEaseApp(
    transactionRepository: TransactionRepository,
    exchangeRepository: ExchangeRepository
) {
    // Set up navigation
    AppNavigation(transactionRepository, exchangeRepository)
}