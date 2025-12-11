package com.example.budgetease.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.budgetease.dao.ExchangeRateDao
import com.example.budgetease.dao.TransactionDao
import com.example.budgetease.model.ExchangeRate
import net.sqlcipher.database.SupportFactory
import com.example.budgetease.model.Transaction

@Database(
    entities = [Transaction::class, ExchangeRate::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    // Transaction DAO
    abstract fun transactionDao(): TransactionDao
    // ExchangeRate DAO
    abstract fun exchangeRateDao(): ExchangeRateDao

    companion object {
        @Volatile
        // Singleton instance
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val passphrase = DatabaseEncryptionHelper.getPassphrase(context)
                val factory = SupportFactory(passphrase)
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "budgetease_database"
                )
                    // Enable DB encryption
                    .openHelperFactory(factory)
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance // Save instance
                instance // Return instance
            }
        }
    }
}