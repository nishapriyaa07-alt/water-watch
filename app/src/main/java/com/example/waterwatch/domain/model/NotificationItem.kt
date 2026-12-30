package com.example.waterwatch.domain.model

enum class NotificationCategory {
    ANNOUNCEMENT,
    MAINTENANCE,
    OUTAGE,
    REMINDER,
    SYSTEM
}

data class NotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: String,
    val category: NotificationCategory,
    val isRead: Boolean = false,
    val isUrgent: Boolean = false,
    val zone: String? = null
)
