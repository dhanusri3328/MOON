package com.amma.tailoring.utils

import android.content.Context

enum class ClothingType(val label: String, val preferenceKey: String) {
    SAREE("Saree / சேலை", "price_saree"),
    JACKET("Jacket / ஜாக்கெட்", "price_jacket"),
    LINING_JACKET("Lining jacket / லைனிங் ஜாக்கெட்", "price_lining_jacket"),
    PAVADAI("Pavadai / பாவாடை", "price_pavadai"),
    NIGHTY("Nighty / நைட்டி", "price_nighty")
}

object ClothingPricing {
    private const val PREFERENCES = "clothing_pricing"

    fun read(context: Context): Map<ClothingType, Double> {
        val preferences = context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
        return ClothingType.entries.associateWith { preferences.getString(it.preferenceKey, null)?.toDoubleOrNull() ?: 0.0 }
    }

    fun save(context: Context, prices: Map<ClothingType, Double>) {
        context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE).edit().apply {
            prices.forEach { (type, price) -> putString(type.preferenceKey, price.toString()) }
        }.apply()
    }

    fun total(counts: Map<ClothingType, Int>, prices: Map<ClothingType, Double>): Double =
        ClothingType.entries.sumOf { type -> (counts[type] ?: 0) * (prices[type] ?: 0.0) }
}