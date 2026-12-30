package com.example.waterwatch.domain.usecase

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserProfileUseCase @Inject constructor(
    private val repository: UserRepository
) {
    fun execute(): Flow<Resource<User>> {
        return repository.getUserProfile()
    }
}
