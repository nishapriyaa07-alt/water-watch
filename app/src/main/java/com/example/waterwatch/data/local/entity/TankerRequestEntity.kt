package com.example.waterwatch.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tanker_requests")
data class TankerRequestEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val capacityLiters: Int,
    val deliveryAddress: String,
    val zone: String,
    val scheduledDate: String,
    val timeSlot: String,
    val contactPhone: String,
    val status: String,
    val driverContact: String?,
    val estimatedArrival: String?
)
