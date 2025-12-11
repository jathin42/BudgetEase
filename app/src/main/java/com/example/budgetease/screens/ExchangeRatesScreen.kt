package com.example.budgetease.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.viewmodel.ExchangeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExchangeRatesScreen(
    navController: NavController,
    exchangeViewModel: ExchangeViewModel
) {
    val context = LocalContext.current // Get context
    val ratesMap by exchangeViewModel.rates.collectAsState() // Exchange rates
    val isLoading by exchangeViewModel.isLoading.collectAsState() // Loading state
    val errorMessage by exchangeViewModel.errorMessage.collectAsState() // Error state

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Exchange Rates",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                },
                actions = {
                    // Navigate settings (settings icon)
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                // Topbar colors
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Header text
            Text("Exchange Rates", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))

            // Refresh rates
            Button(
                onClick = { exchangeViewModel.loadRates("USD", true) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isLoading) "Refreshing..." else "Refresh Rates")
            }

            Spacer(Modifier.height(16.dp))

            if (isLoading) {
                CircularProgressIndicator() // Show loading
                Spacer(Modifier.height(16.dp))
            } else if (!errorMessage.isNullOrEmpty()) {
                Text(errorMessage!!, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(16.dp))
            }

            if (ratesMap.isEmpty() && !isLoading) {
                Text("No rates available", style = MaterialTheme.typography.bodyLarge)
            } else if (ratesMap.isNotEmpty()) {
                // Top 5 currencies bar chart
                val top5 = ratesMap.toList().sortedByDescending { it.second }.take(5)
                // Section header
                Text("Top 5 Currencies", style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp) // Chart height
                ) {
                    // Draw chart
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val barWidth = size.width / (top5.size * 2f)
                        val maxRate = top5.maxOf { it.second }.toFloat() // Max rate
                        top5.forEachIndexed { index, pair ->
                            val x = index * 2 * barWidth + barWidth / 2
                            val barHeight = (pair.second.toFloat() / maxRate * size.height * 0.8f)

                            drawRect(
                                // Bar color
                                color = Color(0xFF3F51B5),
                                topLeft = Offset(x, size.height - barHeight),
                                size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
                            )

                            val paint = Paint().asFrameworkPaint().apply {
                                color = Color.Black.toArgb() // Text color
                                isAntiAlias = true
                                textSize = 32f // Text size
                                textAlign = android.graphics.Paint.Align.CENTER
                            }

                            drawContext.canvas.nativeCanvas.drawText(
                                pair.first, // Currency label
                                x + barWidth / 2,
                                size.height - barHeight - 10f,
                                paint
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp)) //spacing

                // Full rates list
                LazyColumn {
                    items(ratesMap.toList()) { (currency, rate) ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant // Card color
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                // Currency
                                Text(currency, style = MaterialTheme.typography.bodyLarge)

                                // Rate
                                Text(String.format("%.4f", rate), style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            }
        }
    }
}