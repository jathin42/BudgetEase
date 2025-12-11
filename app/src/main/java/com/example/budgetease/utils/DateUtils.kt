package com.example.budgetease.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    fun todayDate(): String {
        // Date formatter
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        // Format current date
        return sdf.format(Date())
    }
}