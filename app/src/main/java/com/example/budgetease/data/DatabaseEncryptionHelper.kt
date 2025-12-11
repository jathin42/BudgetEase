package com.example.budgetease.data

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import java.security.SecureRandom

/**
 * Helper to generate and persist a DB passphrase in EncryptedSharedPreferences.
 * Used for SQLCipher support factory.
 */
object DatabaseEncryptionHelper {
    // Prefs file name
    private const val PREF_FILE = "budgetease_secure_prefs"

    // Passphrase key
    private const val KEY_PASSPHRASE = "db_passphrase"

    fun getPassphrase(context: Context): ByteArray {
        // Master key
        val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
        val prefs = EncryptedSharedPreferences.create(
            PREF_FILE,
            masterKeyAlias,
            context,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, // Key encryption
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM // Value encryption
        )

        var passphraseBase64 = prefs.getString(KEY_PASSPHRASE, null)
        if (passphraseBase64 == null) {
            // Secure random generator
            val random = SecureRandom()
            val bytes = ByteArray(32)
            random.nextBytes(bytes)
            passphraseBase64 = android.util.Base64.encodeToString(bytes, android.util.Base64.NO_WRAP)
            prefs.edit().putString(KEY_PASSPHRASE, passphraseBase64).apply()
        }
        return android.util.Base64.decode(passphraseBase64, android.util.Base64.NO_WRAP)
    }
}