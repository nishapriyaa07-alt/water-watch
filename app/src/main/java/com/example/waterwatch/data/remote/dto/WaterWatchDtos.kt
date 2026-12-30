package com.example.waterwatch.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequestDto(
    val fullName: String,
    val email: String,
    val phone: String,
    val address: String,
    val zone: String,
    val password: String
)

@Serializable
data class AuthResponseDto(
    val token: String,
    val user: UserDto
)

@Serializable
data class UserDto(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val address: String,
    val zone: String,
    val customerId: String,
    val meterNumber: String,
    val profileImageUri: String? = null
)

@Serializable
data class WaterScheduleDto(
    val id: String,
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

@Serializable
data class NotificationDto(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: String,
    val category: String,
    val isRead: Boolean,
    val isUrgent: Boolean,
    val zone: String? = null
)

@Serializable
data class WaterReportDto(
    val id: String,
    val userId: String,
    val issueType: String,
    val description: String,
    val zone: String,
    val address: String,
    val status: String,
    val timestamp: String,
    val urgencyLevel: String,
    val trackingCode: String,
    val photoUrl: String? = null,
    val responseNotes: String? = null
)
