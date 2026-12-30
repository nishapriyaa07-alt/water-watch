package com.example.waterwatch.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "water_reports")
data class WaterReportEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val issueType: String,
    val description: String,
    val zone: String,
    val address: String,
    val status: String,
    val timestamp: String,
    val urgencyLevel: String,
    val trackingCode: String,
    val photoUrl: String?,
    val responseNotes: String?
)
