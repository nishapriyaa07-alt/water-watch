package com.example.waterwatch.domain.model

data class User(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val address: String,
    val zone: String,
    val customerId: String,
    val meterNumber: String,
    val profileImageUri: String? = null,
    val isNotificationsEnabled: Boolean = true,
    val isDarkMode: Boolean = false
)
