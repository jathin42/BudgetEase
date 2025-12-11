package com.example.budgetease.notifications

import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import android.content.Context

class DailyReminderWorker(appContext: Context, params: WorkerParameters) :
// Background reminder worker
    CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        NotificationHelper.showNotification(
            applicationContext,
            "BudgetEase Reminder", // Notification title
            "Check your expenses today!" // Notification message
        )
        // Task success
        return Result.success()
    }
}