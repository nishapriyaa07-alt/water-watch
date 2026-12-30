package com.example.waterwatch.domain.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.NotificationItem
import kotlinx.coroutines.flow.Flow

interface NotificationRepository {
    fun getNotifications(): Flow<Resource<List<NotificationItem>>>
    suspend fun markAsRead(notificationId: String): Resource<Unit>
    suspend fun markAllAsRead(): Resource<Unit>
    fun getUnreadCount(): Flow<Int>
}
