package com.example.budgetease

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.budgetease.notifications.DailyReminderWorker
import com.example.budgetease.notifications.NotificationHelper
import com.example.budgetease.repository.ExchangeRepository
import com.example.budgetease.repository.TransactionRepository
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

/**
 * MainActivity - entry point.
 * Wires up global things like notification channel and WorkManager scheduling.
 */
class MainActivity : ComponentActivity() {

    private lateinit var transactionRepository: TransactionRepository
    private lateinit var exchangeRepository: ExchangeRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize repositories
        transactionRepository = TransactionRepository(this)
        exchangeRepository = ExchangeRepository(this)

        // Create notification channel (safe to call multiple times)
        NotificationHelper.createNotificationChannel(this)

        // Schedule daily reminder worker
        val workRequest = PeriodicWorkRequestBuilder<DailyReminderWorker>(24, TimeUnit.HOURS).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_reminder",
            androidx.work.ExistingPeriodicWorkPolicy.REPLACE,
            workRequest
        )

        setContent {
            MaterialTheme {
                Surface {
                    // Appnavigation
                    AppNavigation(
                        transactionRepository = transactionRepository,
                        exchangeRepository = exchangeRepository
                    )
                }
            }
        }
    }
}