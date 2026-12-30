package com.example.waterwatch.domain.usecase

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.NotificationItem
import com.example.waterwatch.domain.repository.NotificationRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNotificationsUseCase @Inject constructor(
    private val repository: NotificationRepository
) {
    fun execute(): Flow<Resource<List<NotificationItem>>> {
        return repository.getNotifications()
    }

    suspend fun markAsRead(id: String): Resource<Unit> {
        return repository.markAsRead(id)
    }
}
