package com.example.budgetease.utils

import java.text.NumberFormat
import java.util.Locale

object CurrencyUtils {
    fun formatINR(amount: Double): String {
        // INR formatter
        val nf = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
        // Format amount
        return nf.format(amount)
    }
}