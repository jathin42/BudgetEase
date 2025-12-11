package com.example.budgetease.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.budgetease.viewmodel.TransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(navController: NavController, viewModel: TransactionViewModel) {
    val transactions by viewModel.transactions.collectAsState() // Get transactions

    // Group expenses by category
    val expenseByCategory = remember(transactions) {
        transactions
            // Filter expenses
            .filter { it.type == "Expense" }
            .groupBy { it.category }
            // Sum amounts
            .map { it.key to it.value.sumOf { tx -> tx.amount } }
    }

    // Max value
    val maxAmount = expenseByCategory.maxOfOrNull { it.second } ?: 1.0

    // Selected bar
    var selectedIndex by remember { mutableStateOf(-1) }

    // colors
    val barColorDefault = Color(0xFF3A6EA5) // Default bar
    val barColorSelected = Color(0xFF1E88E5) // Selected bar
    val backgroundColor = Color(0xFFF4F4F4) // Screen background
    val cardColor = Color(0xFFFFFFFF) // Card background
    val textColor = Color(0xFF222222) // Text color
    val tooltipColor = Color(0xFF000000) // Tooltip color

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        // AppBar title
                        "Spending Analytics",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                },
                actions = {
                    // Home button
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                //Topbar colors
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if (expenseByCategory.isEmpty()) {
                Text(
                    "No expense data available", // Empty state
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )
                return@Column
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
                    .background(cardColor, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            // Detect tap
                            detectTapGestures { offset ->
                                val barWidth = 70f
                                val barSpacing = 40f
                                val clickedIndex = ((offset.x - barSpacing) / (barWidth + barSpacing)).toInt()
                                selectedIndex = if (clickedIndex in expenseByCategory.indices) clickedIndex else -1
                            }
                        }
                ) {
                    val chartBottom = size.height - 40f
                    val barWidth = 70f
                    val barSpacing = 40f

                    expenseByCategory.forEachIndexed { index, (category, amount) ->
                        val xPos = index * (barWidth + barSpacing) + barSpacing
                        val barHeight = ((amount / maxAmount) * (chartBottom - 20f)).toFloat()

                        val barColor = if (index == selectedIndex) barColorSelected else barColorDefault // Bar color

                        // Draw bar
                        drawRect(
                            color = barColor,
                            topLeft = Offset(xPos, chartBottom - barHeight),
                            size = Size(barWidth, barHeight),
                            alpha = 0.95f
                        )

                        val categoryPaint = Paint().asFrameworkPaint().apply {
                            color = textColor.toArgb()
                            isAntiAlias = true
                            textSize = 32f
                            textAlign = android.graphics.Paint.Align.CENTER
                            typeface = android.graphics.Typeface.DEFAULT_BOLD
                        }

                        // Draw label
                        drawContext.canvas.nativeCanvas.drawText(
                            category,
                            xPos + barWidth / 2,
                            chartBottom + 35f,
                            categoryPaint
                        )

                        if (index == selectedIndex) {
                            val tooltipPaint = Paint().asFrameworkPaint().apply {
                                color = tooltipColor.toArgb()
                                isAntiAlias = true
                                textSize = 36f
                                textAlign = android.graphics.Paint.Align.CENTER
                                typeface = android.graphics.Typeface.DEFAULT_BOLD
                            }

                            // Draw tooltip
                            drawContext.canvas.nativeCanvas.drawText(
                                "₹${String.format("%.2f", amount)}",
                                xPos + barWidth / 2,
                                chartBottom - barHeight - 20f,
                                tooltipPaint
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp)) // spacing

            // Total expenses
            Text(
                "Total Expense: ₹${expenseByCategory.sumOf { it.second }}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = textColor
            )
        }
    }
}