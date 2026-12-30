package com.example.waterwatch.domain.model

enum class TankerRequestStatus {
    CONFIRMED,
    DISPATCHED,
    DELIVERED,
    CANCELLED
}

data class TankerRequest(
    val id: String,
    val userId: String,
    val capacityLiters: Int,
    val deliveryAddress: String,
    val zone: String,
    val scheduledDate: String,
    val timeSlot: String,
    val contactPhone: String,
    val status: TankerRequestStatus,
    val driverContact: String? = null,
    val estimatedArrival: String? = null
)
