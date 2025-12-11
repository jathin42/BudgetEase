package com.example.budgetease.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class PinManager(context: Context) {

    companion object {
        private const val PREF_FILE = "pin_prefs" // Prefs file name
        private const val KEY_PIN = "user_pin" // PIN key
        private const val KEY_ENABLED = "pin_enabled" // PIN enabled key
        private const val PIN_ATTEMPTS = "pin_attempts" // Attempt counter key
        private const val MAX_ATTEMPTS = 5 // Max attempts
    }

    // Master key scheme
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        context,
        PREF_FILE,
        masterKey,
        // Key encryption
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        // Value encryption
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    // Save PIN
    fun setPin(pin: String) {
        prefs.edit().apply {
            putString(KEY_PIN, pin)
            // Enable PIN
            putBoolean(KEY_ENABLED, true)
            putInt(PIN_ATTEMPTS, 0)
        }.apply()
    }

    // Get stored PIN
    fun verifyPin(pin: String): Boolean {
        val stored = prefs.getString(KEY_PIN, null)

        return if (stored != null && stored == pin) {
            resetAttempts() // Reset attempts
            true
        } else {
            increaseAttempts() // Increment attempts
            false
        }
    }

    // Check PIN enabled
    fun isPinEnabled(): Boolean = prefs.getBoolean(KEY_ENABLED, false)

    // Disable PIN
    fun disablePin() {
        prefs.edit().apply {
            remove(KEY_PIN) // Remove PIN
            putBoolean(KEY_ENABLED, false)
            putInt(PIN_ATTEMPTS, 0)
        }.apply()
    }

    // Get attempts
    fun getAttempts(): Int = prefs.getInt(PIN_ATTEMPTS, 0)

    // Reset counter
    private fun resetAttempts() {
        prefs.edit().putInt(PIN_ATTEMPTS, 0).apply()
    }

    // Increment counter
    private fun increaseAttempts() {
        val count = prefs.getInt(PIN_ATTEMPTS, 0) + 1
        prefs.edit().putInt(PIN_ATTEMPTS, count).apply()
    }

    // Check lockout
    fun isLockedOut(): Boolean = getAttempts() >= MAX_ATTEMPTS
}