package com.example.waterwatch.core.validation

data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String? = null
)
