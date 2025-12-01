package com.example.budgetease.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("BudgetEase", style = MaterialTheme.typography.headlineLarge)

        LaunchedEffect(Unit) {
            delay(1500)
            navController.navigate("dashboard") {
                popUpTo("splash") { inclusive = true }
            }
        }
    }
}
