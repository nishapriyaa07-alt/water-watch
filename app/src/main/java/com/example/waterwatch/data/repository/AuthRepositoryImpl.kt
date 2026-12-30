package com.example.waterwatch.data.repository

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.data.local.dao.UserDao
import com.example.waterwatch.data.mapper.toDomain
import com.example.waterwatch.data.mapper.toEntity
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun login(email: String, password: String): Resource<User> {
        delay(800) // Simulate network delay
        if (email.lowercase() == "error@example.com") {
            return Resource.Error("Invalid credentials provided")
        }

        val user = MockWaterWatchDataSource.mockUser.copy(email = email)
        userDao.insertUser(user.toEntity())
        return Resource.Success(user)
    }

    override suspend fun register(
        fullName: String,
        email: String,
        phone: String,
        address: String,
        zone: String,
        password: String
    ): Resource<User> {
        delay(900) // Simulate network delay
        val newUser = User(
            id = "usr_" + System.currentTimeMillis(),
            fullName = fullName,
            email = email,
            phone = phone,
            address = address,
            zone = zone,
            customerId = "WW-" + (100000..999999).random(),
            meterNumber = "MTR-" + (10000..99999).random(),
            profileImageUri = null,
            isNotificationsEnabled = true,
            isDarkMode = false
        )
        userDao.insertUser(newUser.toEntity())
        return Resource.Success(newUser)
    }

    override suspend fun forgotPassword(email: String): Resource<Unit> {
        delay(600)
        return Resource.Success(Unit)
    }

    override suspend fun logout(): Resource<Unit> {
        userDao.clearUser()
        return Resource.Success(Unit)
    }

    override fun getCurrentUser(): Flow<User?> {
        return userDao.getUser().map { it?.toDomain() }
    }

    override fun isUserLoggedIn(): Flow<Boolean> {
        return userDao.getUser().map { it != null }
    }
}
