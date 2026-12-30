package com.example.waterwatch.core.validation

object FormValidator {

    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun validateEmail(email: String): ValidationResult {
        val trimmed = email.trim()
        if (trimmed.isBlank()) {
            return ValidationResult(false, "Email address is required")
        }
        if (!EMAIL_REGEX.matches(trimmed)) {
            return ValidationResult(false, "Please enter a valid email address")
        }
        return ValidationResult(true)
    }

    fun validatePassword(password: String): ValidationResult {
        if (password.isBlank()) {
            return ValidationResult(false, "Password is required")
        }
        if (password.length < 6) {
            return ValidationResult(false, "Password must be at least 6 characters")
        }
        return ValidationResult(true)
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): ValidationResult {
        if (confirmPassword.isBlank()) {
            return ValidationResult(false, "Please confirm your password")
        }
        if (password != confirmPassword) {
            return ValidationResult(false, "Passwords do not match")
        }
        return ValidationResult(true)
    }

    fun validateFullName(fullName: String): ValidationResult {
        if (fullName.isBlank()) {
            return ValidationResult(false, "Full name is required")
        }
        if (fullName.trim().length < 2) {
            return ValidationResult(false, "Name is too short")
        }
        return ValidationResult(true)
    }

    fun validatePhone(phone: String): ValidationResult {
        if (phone.isBlank()) {
            return ValidationResult(false, "Phone number is required")
        }
        if (phone.length < 10) {
            return ValidationResult(false, "Please enter a valid 10-digit phone number")
        }
        return ValidationResult(true)
    }

    fun validateAddress(address: String): ValidationResult {
        if (address.isBlank()) {
            return ValidationResult(false, "Address/Zone selection is required")
        }
        return ValidationResult(true)
    }

    fun validateField(fieldName: String, value: String): ValidationResult {
        if (value.isBlank()) {
            return ValidationResult(false, "$fieldName is required")
        }
        return ValidationResult(true)
    }
}
