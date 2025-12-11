package com.example.budgetease.repository

import android.content.Context
import com.example.budgetease.data.AppDatabase
import com.example.budgetease.model.ExchangeRate
import com.example.budgetease.remote.ExchangeApiService
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ExchangeRepository(context: Context) {
    private val dao = AppDatabase.getDatabase(context).exchangeRateDao() // DAO instance
    private val gson = Gson() // Gson parser

    private val retrofit = Retrofit.Builder()
        // API base URL
        .baseUrl("https://api.exchangerate-api.com/")

        // JSON converter
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // API service
    private val service = retrofit.create(ExchangeApiService::class.java)

    suspend fun getRates(base: String, forceRefresh: Boolean = false): Map<String, Double> {
        return withContext(Dispatchers.IO) {
            val cached = dao.getRateForBase(base)
            // Current timestamp
            val now = System.currentTimeMillis()
            val cacheValid = cached != null && (now - cached.timestamp) < 1000L * 60 * 60 * 24

            if (!forceRefresh && cacheValid && cached != null) {
                @Suppress("UNCHECKED_CAST")
                return@withContext gson.fromJson(cached.ratesJson, Map::class.java) as Map<String, Double>
            }

            // Fetch from API
            val resp = service.getLatestRates(base)
            val ratesMap = resp.rates // Extract rates
            val json = gson.toJson(ratesMap) // Convert to JSON
            dao.insert(ExchangeRate(base = base, ratesJson = json, timestamp = now))
            ratesMap // Return rates
        }
    }
}