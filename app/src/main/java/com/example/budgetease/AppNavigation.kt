package com.example.budgetease

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.budgetease.repository.ExchangeRepository
import com.example.budgetease.repository.TransactionRepository
import com.example.budgetease.screens.*
import com.example.budgetease.security.PinManager
import com.example.budgetease.viewmodel.ExchangeViewModel
import com.example.budgetease.viewmodel.ExchangeViewModelFactory
import com.example.budgetease.viewmodel.TransactionViewModel
import com.example.budgetease.viewmodel.TransactionViewModelFactory

@Composable
fun AppNavigation(
    transactionRepository: TransactionRepository,
    exchangeRepository: ExchangeRepository
) {
    val navController = rememberNavController()
    val context = LocalContext.current

    // ViewModels
    val transactionViewModel: TransactionViewModel = viewModel(
        factory = TransactionViewModelFactory(transactionRepository)
    )

    val exchangeViewModel: ExchangeViewModel = viewModel(
        factory = ExchangeViewModelFactory(exchangeRepository)
    )

    val pinManager = PinManager(context)

    // Navigation graph
    NavHost(navController = navController, startDestination = "splash") {

        // Splash Screen
        composable("splash") {
            SplashScreen(navController = navController, pinManager = pinManager)
        }

        // PIN Lock Screen
        composable("pinlock") {
            PinLockScreen(
                navController = navController,
                pinManager = pinManager
            ) {
                // Unlock callback
                navController.navigate("dashboard") {
                    popUpTo("splash") { inclusive = true }
                }
            }
        }

        // Dashboard Screen
        composable("dashboard") {
            DashboardScreen(
                navController = navController,
                viewModel = transactionViewModel,
                onOpenSettings = { navController.navigate("settings") }
            )
        }

        // Add Transaction Screen
        composable("addExpense") {
            AddExpenseScreen(navController = navController, viewModel = transactionViewModel)
        }

        // Transaction History Screen
        composable("history") {
            HistoryScreen(navController = navController, viewModel = transactionViewModel)
        }

        // Analytics Screen
        composable("analytics") {
            AnalyticsScreen(navController = navController, viewModel = transactionViewModel)
        }

        // Settings Screen
        composable("settings") {
            SettingsScreen(
                navController = navController,
                exchangeViewModel = exchangeViewModel
            )
        }

        // Exchange Rates Screen
        composable("exchangeRates") {
            ExchangeRatesScreen(
                navController = navController,
                exchangeViewModel = exchangeViewModel
            )
        }


        // Notifications Screen
        composable("notifications") {
            NotificationsScreen(navController = navController)
        }
    }
}