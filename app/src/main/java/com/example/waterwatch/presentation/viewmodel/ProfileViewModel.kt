package com.example.waterwatch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.core.validation.FormValidator
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.repository.AuthRepository
import com.example.waterwatch.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = true,
    val isLoggedOut: Boolean = false,
    val isProfileSaved: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        observeProfile()
    }

    private fun observeProfile() {
        viewModelScope.launch {
            userRepository.getUserProfile().collect { res ->
                when (res) {
                    is Resource.Success -> {
                        _uiState.value = _uiState.value.copy(
                            user = res.data,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                    is Resource.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = res.message
                        )
                    }
                    is Resource.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true)
                    }
                }
            }
        }
    }

    fun updateZone(zone: String) {
        viewModelScope.launch {
            val result = userRepository.updateSelectedZone(zone)
            if (result is Resource.Error) {
                _uiState.value = _uiState.value.copy(errorMessage = result.message)
            }
        }
    }

    fun toggleNotifications(enabled: Boolean) {
        viewModelScope.launch {
            val result = userRepository.toggleNotifications(enabled)
            if (result is Resource.Error) {
                _uiState.value = _uiState.value.copy(errorMessage = result.message)
            }
        }
    }

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            val result = userRepository.toggleDarkMode(enabled)
            if (result is Resource.Error) {
                _uiState.value = _uiState.value.copy(errorMessage = result.message)
            }
        }
    }

    fun updateProfile(fullName: String, phone: String, address: String) {
        val currentUser = _uiState.value.user ?: return
        val nameCheck = FormValidator.validateFullName(fullName)
        if (!nameCheck.isValid) {
            _uiState.value = _uiState.value.copy(errorMessage = nameCheck.errorMessage)
            return
        }
        val phoneCheck = FormValidator.validatePhone(phone)
        if (!phoneCheck.isValid) {
            _uiState.value = _uiState.value.copy(errorMessage = phoneCheck.errorMessage)
            return
        }
        val addressCheck = FormValidator.validateAddress(address)
        if (!addressCheck.isValid) {
            _uiState.value = _uiState.value.copy(errorMessage = addressCheck.errorMessage)
            return
        }

        viewModelScope.launch {
            val updated = currentUser.copy(
                fullName = fullName.trim(),
                phone = phone.trim(),
                address = address.trim()
            )
            when (val result = userRepository.updateProfile(updated)) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isProfileSaved = true,
                        errorMessage = null
                    )
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(errorMessage = result.message)
                }
                is Resource.Loading -> Unit
            }
        }
    }

    fun clearProfileSavedFlag() {
        _uiState.value = _uiState.value.copy(isProfileSaved = false, errorMessage = null)
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _uiState.value = _uiState.value.copy(isLoggedOut = true)
        }
    }
}
