package com.example.budgetease.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.security.PinManager
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController, pinManager: PinManager) {
    // Animate text alpha for a smooth fade-in effect
    val alphaAnim = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        alphaAnim.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1200, easing = LinearOutSlowInEasing)
        )

        // total splash delay
        delay(1500)

        // Navigate based on PIN state
        if (pinManager.isPinEnabled()) {
            navController.navigate("pinlock") {
                popUpTo("splash") { inclusive = true }
            }
        } else {
            navController.navigate("dashboard") {
                popUpTo("splash") { inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Splash Screen Text
        Text(
            "BudgetEase",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(16.dp).alpha(alphaAnim.value)
        )
    }
}