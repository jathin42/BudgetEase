package com.example.budgetease.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.budgetease.security.PinManager

class PinLockActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize PIN manager
        val pinManager = PinManager(this)

        setContent {
            PinLockScreen(
                // Pass PIN manager
                pinManager = pinManager,
                // Finish activity on unlock
                onUnlocked = { finish() }
            )
        }
    }
}