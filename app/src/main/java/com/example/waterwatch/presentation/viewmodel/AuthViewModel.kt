package com.example.waterwatch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterwatch.core.common.Resource
import com.example.waterwatch.core.common.UiState
import com.example.waterwatch.domain.model.User
import com.example.waterwatch.domain.repository.AuthRepository
import com.example.waterwatch.domain.usecase.AuthenticateUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false
)

data class RegisterUiState(
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val address: String = "",
    val zone: String = "Zone 1 - Blue Bay Harbour",
    val password: String = "",
    val confirmPassword: String = "",
    val fullNameError: String? = null,
    val emailError: String? = null,
    val phoneError: String? = null,
    val addressError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authUseCase: AuthenticateUserUseCase,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow(LoginUiState())
    val loginState: StateFlow<LoginUiState> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow(RegisterUiState())
    val registerState: StateFlow<RegisterUiState> = _registerState.asStateFlow()

    private val _forgotPasswordState = MutableStateFlow<UiState<String>>(UiState.Idle())
    val forgotPasswordState: StateFlow<UiState<String>> = _forgotPasswordState.asStateFlow()

    fun onLoginEmailChanged(email: String) {
        _loginState.value = _loginState.value.copy(email = email, emailError = null, errorMessage = null)
    }

    fun onLoginPasswordChanged(password: String) {
        _loginState.value = _loginState.value.copy(password = password, passwordError = null, errorMessage = null)
    }

    fun login() {
        val email = _loginState.value.email
        val password = _loginState.value.password

        viewModelScope.launch {
            _loginState.value = _loginState.value.copy(isLoading = true, errorMessage = null)
            when (val result = authUseCase.login(email, password)) {
                is Resource.Success -> {
                    _loginState.value = _loginState.value.copy(isLoading = false, isSuccess = true)
                }
                is Resource.Error -> {
                    _loginState.value = _loginState.value.copy(isLoading = false, errorMessage = result.message)
                }
                is Resource.Loading -> {}
            }
        }
    }

    fun onRegisterNameChanged(name: String) {
        _registerState.value = _registerState.value.copy(fullName = name, fullNameError = null)
    }

    fun onRegisterEmailChanged(email: String) {
        _registerState.value = _registerState.value.copy(email = email, emailError = null)
    }

    fun onRegisterPhoneChanged(phone: String) {
        _registerState.value = _registerState.value.copy(phone = phone, phoneError = null)
    }

    fun onRegisterAddressChanged(address: String) {
        _registerState.value = _registerState.value.copy(address = address, addressError = null)
    }

    fun onRegisterZoneChanged(zone: String) {
        _registerState.value = _registerState.value.copy(zone = zone)
    }

    fun onRegisterPasswordChanged(password: String) {
        _registerState.value = _registerState.value.copy(password = password, passwordError = null)
    }

    fun onRegisterConfirmPasswordChanged(confirm: String) {
        _registerState.value = _registerState.value.copy(confirmPassword = confirm, confirmPasswordError = null)
    }

    fun register() {
        val state = _registerState.value
        viewModelScope.launch {
            _registerState.value = state.copy(isLoading = true, errorMessage = null)
            val result = authUseCase.register(
                state.fullName,
                state.email,
                state.phone,
                state.address,
                state.zone,
                state.password,
                state.confirmPassword
            )
            when (result) {
                is Resource.Success -> {
                    _registerState.value = _registerState.value.copy(isLoading = false, isSuccess = true)
                }
                is Resource.Error -> {
                    _registerState.value = _registerState.value.copy(isLoading = false, errorMessage = result.message)
                }
                is Resource.Loading -> {}
            }
        }
    }

    fun sendPasswordReset(email: String) {
        viewModelScope.launch {
            _forgotPasswordState.value = UiState.Loading()
            when (val result = authUseCase.forgotPassword(email)) {
                is Resource.Success -> {
                    _forgotPasswordState.value = UiState.Success("Password reset email sent successfully!")
                }
                is Resource.Error -> {
                    _forgotPasswordState.value = UiState.Error(result.message ?: "Failed to send reset email")
                }
                is Resource.Loading -> {}
            }
        }
    }
}
