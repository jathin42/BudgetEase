package com.example.budgetease.remote

import retrofit2.http.GET
import retrofit2.http.Path

data class RatesResponse(
    val base: String, // Base currency
    val date: String?, // Rate date
    val rates: Map<String, Double> // Currency rates
)

interface ExchangeApiService {
    @GET("v4/latest/{base}")
    // Fetch latest rates
    suspend fun getLatestRates(@Path("base") base: String): RatesResponse
}