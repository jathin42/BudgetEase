package com.example.budgetease.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.data.Transaction
import com.example.budgetease.viewmodel.TransactionViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun AddExpenseScreen(navController: NavController, viewModel: TransactionViewModel) {
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("Expense") }

    val todayDate = remember {
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Add Transaction", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        TextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Category") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        Text("Type:", style = MaterialTheme.typography.bodyLarge)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = { type = "Income" }, enabled = type != "Income") { Text("Income") }
            Button(onClick = { type = "Expense" }, enabled = type != "Expense") { Text("Expense") }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                if (amount.isNotEmpty() && category.isNotEmpty()) {
                    viewModel.addTransaction(
                        Transaction(
                            type = type,
                            category = category,
                            amount = amount.toDoubleOrNull() ?: 0.0,
                            date = todayDate
                        )
                    )
                    navController.navigate("history")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Save") }
    }
}
