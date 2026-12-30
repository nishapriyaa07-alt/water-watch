package com.example.waterwatch.domain.model

data class WaterQuality(
    val phLevel: Double,
    val turbidityNtu: Double,
    val chlorineMgL: Double,
    val statusText: String,
    val isSafeToDrink: Boolean
)

data class WaterUsage(
    val todayLiters: Int,
    val weeklyAverageLiters: Int,
    val monthlyTotalLiters: Int,
    val targetLimitLiters: Int,
    val quality: WaterQuality
)
