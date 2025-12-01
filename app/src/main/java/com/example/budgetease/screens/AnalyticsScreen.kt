package com.example.budgetease.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.budgetease.viewmodel.TransactionViewModel

@Composable
fun AnalyticsScreen(navController: androidx.navigation.NavController, viewModel: TransactionViewModel) {
    val transactions by viewModel.transactions.collectAsState()

    val expenseByCategory = transactions
        .filter { it.type == "Expense" }
        .groupBy { it.category }
        .map { it.key to it.value.sumOf { tx -> tx.amount } }

    val maxAmount = expenseByCategory.maxOfOrNull { it.second } ?: 1.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Spending Analytics", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))

        if (expenseByCategory.isEmpty()) {
            Text("No expense data available", style = MaterialTheme.typography.bodyLarge)
            return@Column
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val barSpacing = 40f
                val barWidth = 70f
                val chartBottom = size.height - 40f

                expenseByCategory.forEachIndexed { index, (category, amount) ->
                    val xPos = index * (barWidth + barSpacing) + barSpacing
                    val barHeight = ((amount / maxAmount) * (chartBottom - 20f)).toFloat()

                    drawRect(
                        color = Color(0xFF3F51B5),
                        topLeft = Offset(xPos, chartBottom - barHeight),
                        size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
                    )

                    val paint = Paint().asFrameworkPaint().apply {
                        color = Color.Black.toArgb()
                        isAntiAlias = true
                        textSize = 32f
                        textAlign = android.graphics.Paint.Align.CENTER
                    }

                    drawContext.canvas.nativeCanvas.drawText(
                        category,
                        xPos + barWidth / 2,
                        chartBottom + 35f,
                        paint
                    )
                }
            }
        }
    }
}
