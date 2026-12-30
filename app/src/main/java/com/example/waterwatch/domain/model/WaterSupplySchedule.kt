package com.example.waterwatch.domain.model

enum class SupplyStatus {
    ACTIVE,
    UPCOMING,
    COMPLETED,
    MAINTENANCE,
    DISRUPTED
}

data class WaterSupplySchedule(
    val id: String,
    val zoneName: String,
    val title: String,
    val startTime: String,
    val endTime: String,
    val date: String,
    val status: SupplyStatus,
    val pressureLevel: String,
    val reservoirSource: String,
    val durationHours: Double,
    val description: String
)
