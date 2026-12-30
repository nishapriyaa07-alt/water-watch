package com.example.waterwatch.data.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.local.dao.NotificationDao
import com.example.waterwatch.data.mapper.toDomain
import com.example.waterwatch.data.mapper.toEntity
import com.example.waterwatch.domain.model.NotificationItem
import com.example.waterwatch.domain.repository.NotificationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationRepositoryImpl @Inject constructor(
    private val notificationDao: NotificationDao
) : NotificationRepository {

    private suspend fun ensureSeeded() {
        if (notificationDao.getCount() == 0) {
            // Development fallback seed until a real backend API is connected.
            notificationDao.insertNotifications(
                MockWaterWatchDataSource.mockNotifications.map { it.toEntity() }
            )
        }
    }

    override fun getNotifications(): Flow<Resource<List<NotificationItem>>> = flow {
        emit(Resource.Loading())
        ensureSeeded()
        emitAll(
            notificationDao.getNotifications().map { entities ->
                Resource.Success(entities.map { it.toDomain() }) as Resource<List<NotificationItem>>
            }
        )
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Failed to load notifications"))
    }

    override suspend fun markAsRead(notificationId: String): Resource<Unit> {
        return try {
            notificationDao.markAsRead(notificationId)
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update notification")
        }
    }

    override suspend fun markAllAsRead(): Resource<Unit> {
        return try {
            notificationDao.markAllAsRead()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to mark notifications as read")
        }
    }

    override fun getUnreadCount(): Flow<Int> = notificationDao.getUnreadCount()
}
