package com.amma.tailoring.utils

import java.text.NumberFormat
import java.util.Locale

object CurrencyUtils {
    fun format(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
        return format.format(amount)
    }

    fun remaining(total: Double, paid: Double): Double = (total - paid).coerceAtLeast(0.0)
}
