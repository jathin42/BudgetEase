package com.example.budgetease.repository

import androidx.compose.runtime.mutableStateListOf

data class AppNotification(
    val id: Long, // Notification ID
    val title: String, // Notification title
    val message: String, // Notification message
    val transactionId: Long? = null // Related transaction
)

object NotificationRepository {
    // Notification list
    val notifications = mutableStateListOf<AppNotification>()

    // Add new notification
    fun addNotification(notification: AppNotification) {
        notifications.add(0, notification)
    }

    // Remove notification
    fun removeNotification(notification: AppNotification) {
        notifications.remove(notification)
    }

    // Clear all notifications
    fun clearAllNotifications() {
        notifications.clear()
    }
}