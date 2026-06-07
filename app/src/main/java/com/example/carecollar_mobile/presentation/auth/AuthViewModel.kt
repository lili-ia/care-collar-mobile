package com.example.carecollar_mobile.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.usecase.LoginUseCase
import com.example.carecollar_mobile.domain.usecase.LogoutUseCase
import com.example.carecollar_mobile.domain.usecase.RegisterFcmTokenUseCase
import com.example.carecollar_mobile.domain.usecase.RegisterUseCase
import com.example.carecollar_mobile.util.ApiResult
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
)

sealed interface AuthEvent {
    data object LoginSuccess : AuthEvent
    data object RegisterSuccess : AuthEvent
    data object LogoutSuccess : AuthEvent
}

class AuthViewModel(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val registerFcmTokenUseCase: RegisterFcmTokenUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    private val _events = Channel<AuthEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = loginUseCase(email, password)) {
                is ApiResult.Success -> {
                    syncFcmToken()
                    _events.send(AuthEvent.LoginSuccess)
                }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message) }
            }
            _uiState.update { it.copy(isLoading = false) }
        }
    }

    fun register(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = registerUseCase(email, password)) {
                is ApiResult.Success -> {
                    syncFcmToken()
                    _events.send(AuthEvent.RegisterSuccess)
                }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message) }
            }
            _uiState.update { it.copy(isLoading = false) }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
            _events.send(AuthEvent.LogoutSuccess)
        }
    }

    fun clearError() = _uiState.update { it.copy(error = null) }

    private fun syncFcmToken() {
        FirebaseMessaging.getInstance().token.addOnSuccessListener { token ->
            viewModelScope.launch { registerFcmTokenUseCase(token) }
        }
    }
}
