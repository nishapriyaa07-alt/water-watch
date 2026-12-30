package com.example.waterwatch.domain.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUserProfile(): Flow<Resource<User>>
    suspend fun updateProfile(user: User): Resource<User>
    suspend fun updateSelectedZone(zone: String): Resource<Unit>
    suspend fun toggleNotifications(enabled: Boolean): Resource<Unit>
    suspend fun toggleDarkMode(enabled: Boolean): Resource<Unit>
}
