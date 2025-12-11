package com.example.budgetease.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.viewmodel.TransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: TransactionViewModel,
    onOpenSettings: () -> Unit
) {
    val transactions by viewModel.transactions.collectAsState(initial = emptyList()) // Get transactions

    val totalIncome = transactions.filter { it.type == "Income" }.sumOf { it.amount } // Calculate income
    val totalExpense = transactions.filter { it.type == "Expense" }.sumOf { it.amount } // Calculate expenses
    val balance = totalIncome - totalExpense // Calculate balance

    Scaffold(
        // topbar
        topBar = {
            TopAppBar(
                // AppBar title
                title = { Text("Dashboard") },
                actions = {
                    // Notifications button
                    IconButton(onClick = { navController.navigate("notifications") }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                },
                // Topbar colors
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            // Bottombar colors
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Home button
                    IconButton(onClick = { /* Home action */ }) {
                        Icon(Icons.Default.Home, contentDescription = "Home")
                    }
                    // Analytics button
                    IconButton(onClick = { navController.navigate("analytics") }) {
                        Icon(Icons.Default.ShowChart, contentDescription = "Analytics")
                    }
                    // History button
                    IconButton(onClick = { navController.navigate("history") }) {
                        Icon(Icons.Default.History, contentDescription = "History")
                    }
                    // Settings button
                    IconButton(onClick = onOpenSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            }
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp) // Column spacing
            ) {
                // Total Income
                SummaryCardC(
                    title = "Total Income",
                    amount = totalIncome,
                    color = Color(0xFF4CAF50),
                    icon = Icons.Default.AttachMoney,
                    fullWidth = true
                )

                // Total Expenses & Balance
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp) // Row spacing
                ) {
                    // Expense card box
                    Box(modifier = Modifier.weight(1f)) {
                        SummaryCardC(
                            title = "Total Expenses",
                            amount = totalExpense,
                            color = Color(0xFFF44336),
                            icon = Icons.Default.MoneyOff
                        )
                    }
                    // Balance card box
                    Box(modifier = Modifier.weight(1f)) {
                        SummaryCardC(
                            title = "Balance",
                            amount = balance,
                            color = Color(0xFFFF9800),
                            icon = Icons.Default.AccountBalance
                        )
                    }
                }

                // Action Buttons 2x2 Grid
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp) // Column spacing
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp) // Row spacing
                    ) {
                        // Add Expense Button
                        DashboardButton(
                            title = "Add Expense",
                            icon = Icons.Default.AttachMoney,
                            onClick = { navController.navigate("addExpense") },
                            modifier = Modifier.weight(1f)
                        )
                        // View History Button
                        DashboardButton(
                            title = "View History",
                            icon = Icons.Default.History,
                            onClick = { navController.navigate("history") },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp) // Row spacing
                    ) {
                        // Analytics Button
                        DashboardButton(
                            title = "Analytics",
                            icon = Icons.Default.ShowChart,
                            onClick = { navController.navigate("analytics") },
                            modifier = Modifier.weight(1f)
                        )

                        // Settings Button
                        DashboardButton(
                            title = "Settings",
                            icon = Icons.Default.Settings,
                            onClick = onOpenSettings,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    )
}

@Composable
fun SummaryCardC(
    title: String,
    amount: Double,
    color: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    fullWidth: Boolean = false
) {
    val modifier = if (fullWidth) {
        Modifier
            .fillMaxWidth()
            .height(120.dp)
    } else {
        Modifier
            .fillMaxSize()
            .height(120.dp)
    }

    // Card
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.2f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Card icon
            Icon(icon, contentDescription = title, tint = color, modifier = Modifier.size(36.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                // Title
                Text(title, style = MaterialTheme.typography.bodyMedium, color = color)

                // Amount
                Text("₹${String.format("%.2f", amount)}", style = MaterialTheme.typography.titleMedium, color = color)
            }
        }
    }
}

@Composable
fun DashboardButton(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick, // Button click
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon
            Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))

            // Button text
            Text(title, color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
    }
}