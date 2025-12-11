package com.example.budgetease.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

object RetrofitClient {
    // API base URL
    private const val BASE_URL = "https://api.exchangerate-api.com/"

    private val client by lazy {
        // Logging interceptor
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }
        // OkHttp client
        OkHttpClient.Builder().addInterceptor(logging).build()
    }

    val instance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // Set base URL
            .client(client) // Attach client
            .addConverterFactory(GsonConverterFactory.create()) // JSON converter
            .build() // Build Retrofit
    }
}