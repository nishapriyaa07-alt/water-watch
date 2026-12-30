package com.example.waterwatch.core.common

sealed interface UiState<out T> {
    data class Idle<T>(val dummy: String = "") : UiState<T>
    data class Loading<T>(val message: String = "") : UiState<T>
    data class Success<T>(val data: T) : UiState<T>
    data class Error<T>(val message: String, val data: T? = null) : UiState<T>
    data class Empty<T>(val message: String = "") : UiState<T>
}
