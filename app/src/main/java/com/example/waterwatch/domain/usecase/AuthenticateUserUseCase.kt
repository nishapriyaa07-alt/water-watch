package com.example.waterwatch.domain.usecase

import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.core.validation.FormValidator
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.repository.AuthRepository
import javax.inject.Inject

class AuthenticateUserUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend fun login(email: String, password: String): Resource<User> {
        val emailValidation = FormValidator.validateEmail(email)
        if (!emailValidation.isValid) {
            return Resource.Error(emailValidation.errorMessage ?: "Invalid email")
        }

        val passwordValidation = FormValidator.validatePassword(password)
        if (!passwordValidation.isValid) {
            return Resource.Error(passwordValidation.errorMessage ?: "Invalid password")
        }

        return authRepository.login(email.trim(), password)
    }

    suspend fun register(
        fullName: String,
        email: String,
        phone: String,
        address: String,
        zone: String,
        password: String,
        confirmPassword: String
    ): Resource<User> {
        val nameValidation = FormValidator.validateFullName(fullName)
        if (!nameValidation.isValid) return Resource.Error(nameValidation.errorMessage!!)

        val emailValidation = FormValidator.validateEmail(email)
        if (!emailValidation.isValid) return Resource.Error(emailValidation.errorMessage!!)

        val phoneValidation = FormValidator.validatePhone(phone)
        if (!phoneValidation.isValid) return Resource.Error(phoneValidation.errorMessage!!)

        val addressValidation = FormValidator.validateAddress(address)
        if (!addressValidation.isValid) return Resource.Error(addressValidation.errorMessage!!)

        val passwordValidation = FormValidator.validatePassword(password)
        if (!passwordValidation.isValid) return Resource.Error(passwordValidation.errorMessage!!)

        val confirmValidation = FormValidator.validateConfirmPassword(password, confirmPassword)
        if (!confirmValidation.isValid) return Resource.Error(confirmValidation.errorMessage!!)

        return authRepository.register(
            fullName.trim(),
            email.trim(),
            phone.trim(),
            address.trim(),
            zone,
            password
        )
    }

    suspend fun forgotPassword(email: String): Resource<Unit> {
        val emailValidation = FormValidator.validateEmail(email)
        if (!emailValidation.isValid) return Resource.Error(emailValidation.errorMessage!!)
        return authRepository.forgotPassword(email.trim())
    }
}
