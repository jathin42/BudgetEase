package com.example.budgetease.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.model.Transaction
import com.example.budgetease.repository.AppNotification
import com.example.budgetease.repository.NotificationRepository
import com.example.budgetease.viewmodel.TransactionViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(navController: NavController, viewModel: TransactionViewModel) {

    // Amount input
    var amount by remember { mutableStateOf("") }

    // Category input
    var category by remember { mutableStateOf("") }

    // Transaction type
    var type by remember { mutableStateOf("Expense") }

    // Current date
    val todayDate = remember {
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    }

    Scaffold(
        topBar = {
            // TopApp Bar
            TopAppBar(
                title = {
                    Text(
                        // AppBar title
                        "Add Transaction",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                },

                // Home icon
                actions = {
                    IconButton(onClick = { navController.popBackStack() }) { // Home button
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },

                // TopApp Bar Colors
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },

        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // Update amount
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                // Update category
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                // Type label
                Text("Type", style = MaterialTheme.typography.bodyLarge)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Set Income type
                    Button(
                        onClick = { type = "Income" },
                        enabled = type != "Income",
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Income") }

                    // Set Expense type
                    Button(
                        onClick = { type = "Expense" },
                        enabled = type != "Expense",
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Expense") }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        // Validate input
                        if (amount.isNotEmpty() && category.isNotEmpty()) {
                            val transaction = Transaction(
                                type = type,
                                category = category,
                                amount = amount.toDoubleOrNull() ?: 0.0,
                                date = todayDate
                            )

                            // Add transaction
                            viewModel.addTransaction(transaction) { transactionId ->
                                // Add notification
                                NotificationRepository.addNotification(
                                    AppNotification(
                                        id = transactionId,
                                        title = "$type Added",
                                        message = "₹${transaction.amount} for ${transaction.category}",
                                        transactionId = transactionId
                                    )
                                )
                                // Go back
                                navController.popBackStack()
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    // Save button
                    Text("Save", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    )
}