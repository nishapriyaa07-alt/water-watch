package com.example.waterwatch.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val address: String,
    val zone: String,
    val customerId: String,
    val meterNumber: String,
    val profileImageUri: String?,
    val isNotificationsEnabled: Boolean,
    val isDarkMode: Boolean
)
