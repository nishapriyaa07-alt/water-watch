package com.example.waterwatch.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "supply_schedules")
data class SupplyScheduleEntity(
    @PrimaryKey val id: String,
    val zoneName: String,
    val title: String,
    val startTime: String,
    val endTime: String,
    val date: String,
    val status: String,
    val pressureLevel: String,
    val reservoirSource: String,
    val durationHours: Double,
    val description: String
)
