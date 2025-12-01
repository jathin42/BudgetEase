package com.example.budgetease.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.viewmodel.TransactionViewModel

@Composable
fun HistoryScreen(navController: NavController, viewModel: TransactionViewModel) {
    val transactions by viewModel.transactions.collectAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Transaction History", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(transactions) { tx ->
                Card(
                    modifier = Modifier
                        .padding(vertical = 6.dp)
                        .fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Type: ${tx.type}", style = MaterialTheme.typography.bodyLarge)
                        Text("Category: ${tx.category}")
                        Text("Amount: ₹${tx.amount}")
                        Text("Date: ${tx.date}")
                    }
                }
            }
        }
    }
}
