package com.example.budgetease.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetease.repository.NotificationRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(navController: NavController) {
    // Get notifications
    val notifications = NotificationRepository.notifications

    Scaffold(
        topBar = {
            // Topbar
            TopAppBar(
                title = {
                    Text(
                        "Notifications",
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                },

                // Home icon
                actions = {
                    // Go home
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },

                // Top bar colors
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        content = { padding ->
            // No notifications
            if (notifications.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    // Empty text
                    Text("No notifications yet.", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    // Iterate notifications
                    items(notifications) { notification ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                // Card color
                                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable {
                                            // Navigate to transaction
                                            notification.transactionId?.let { id ->
                                                navController.navigate("history/$id")
                                            }
                                        }
                                ) {
                                    // Title
                                    Text(notification.title, style = MaterialTheme.typography.bodyLarge)

                                    Spacer(modifier = Modifier.height(4.dp))

                                    // Message
                                    Text(notification.message, style = MaterialTheme.typography.bodyMedium)
                                }

                                // Delete notification
                                IconButton(
                                    onClick = { NotificationRepository.removeNotification(notification) }
                                ) {
                                    // Icon description
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Delete Notification"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    )
}