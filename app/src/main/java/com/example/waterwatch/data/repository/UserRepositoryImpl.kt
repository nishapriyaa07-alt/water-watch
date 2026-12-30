package com.example.waterwatch.data.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.local.dao.UserDao
import com.example.waterwatch.data.mapper.toDomain
import com.example.waterwatch.data.mapper.toEntity
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {

    private suspend fun currentOrFallbackUser(): User {
        return userDao.getUser().firstOrNull()?.toDomain() ?: MockWaterWatchDataSource.mockUser
    }

    override fun getUserProfile(): Flow<Resource<User>> = flow {
        emit(Resource.Loading())
        emitAll(
            userDao.getUser().map { entity ->
                val user = entity?.toDomain() ?: MockWaterWatchDataSource.mockUser
                Resource.Success(user) as Resource<User>
            }
        )
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Failed to load user profile"))
    }

    override suspend fun updateProfile(user: User): Resource<User> {
        return try {
            userDao.insertUser(user.toEntity())
            Resource.Success(user)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update profile")
        }
    }

    override suspend fun updateSelectedZone(zone: String): Resource<Unit> {
        return try {
            val updated = currentOrFallbackUser().copy(zone = zone)
            userDao.insertUser(updated.toEntity())
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update zone")
        }
    }

    override suspend fun toggleNotifications(enabled: Boolean): Resource<Unit> {
        return try {
            val updated = currentOrFallbackUser().copy(isNotificationsEnabled = enabled)
            userDao.insertUser(updated.toEntity())
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update notification preference")
        }
    }

    override suspend fun toggleDarkMode(enabled: Boolean): Resource<Unit> {
        return try {
            val updated = currentOrFallbackUser().copy(isDarkMode = enabled)
            userDao.insertUser(updated.toEntity())
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update theme preference")
        }
    }
}
