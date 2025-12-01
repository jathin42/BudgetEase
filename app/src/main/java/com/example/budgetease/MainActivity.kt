package com.example.budgetease

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.budgetease.screens.*
import com.example.budgetease.repository.TransactionRepository
import com.example.budgetease.viewmodel.TransactionViewModel
import com.example.budgetease.viewmodel.TransactionViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var repository: TransactionRepository
    private val viewModel: TransactionViewModel by viewModels {
        TransactionViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        repository = TransactionRepository(this)

        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "splash"
                    ) {
                        composable("splash") { SplashScreen(navController) }
                        composable("dashboard") { DashboardScreen(navController, viewModel) }
                        composable("addExpense") { AddExpenseScreen(navController, viewModel) }
                        composable("history") { HistoryScreen(navController, viewModel) }
                        composable("analytics") { AnalyticsScreen(navController, viewModel) }
                    }
                }
            }
        }
    }
}
