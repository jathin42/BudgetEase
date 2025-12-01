package com.example.budgetease.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.viewmodel.TransactionViewModel

@Composable
fun DashboardScreen(navController: NavController, viewModel: TransactionViewModel) {
    val transactions by viewModel.transactions.collectAsState(initial = emptyList())

    val totalIncome = transactions.filter { it.type == "Income" }.sumOf { it.amount }
    val totalExpense = transactions.filter { it.type == "Expense" }.sumOf { it.amount }
    val balance = totalIncome - totalExpense

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Dashboard", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))

        Text("Total Income: ₹$totalIncome", style = MaterialTheme.typography.bodyLarge)
        Text("Total Expenses: ₹$totalExpense", style = MaterialTheme.typography.bodyLarge)
        Text("Balance: ₹$balance", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate("addExpense") },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Add Expense / Income") }

        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { navController.navigate("history") },
            modifier = Modifier.fillMaxWidth()
        ) { Text("View History") }

        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { navController.navigate("analytics") },
            modifier = Modifier.fillMaxWidth()
        ) { Text("View Analytics") }
    }
}
