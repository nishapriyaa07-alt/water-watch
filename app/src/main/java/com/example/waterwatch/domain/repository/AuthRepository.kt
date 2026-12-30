package com.example.waterwatch.domain.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): Resource<User>
    suspend fun register(
        fullName: String,
        email: String,
        phone: String,
        address: String,
        zone: String,
        password: String
    ): Resource<User>
    suspend fun forgotPassword(email: String): Resource<Unit>
    suspend fun logout(): Resource<Unit>
    fun getCurrentUser(): Flow<User?>
    fun isUserLoggedIn(): Flow<Boolean>
}
