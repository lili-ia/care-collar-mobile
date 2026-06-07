package com.example.carecollar_mobile.presentation.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.model.AppNotification
import com.example.carecollar_mobile.domain.usecase.GetNotificationsUseCase
import com.example.carecollar_mobile.domain.usecase.MarkNotificationReadUseCase
import com.example.carecollar_mobile.util.ApiResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NotificationUiState(
    val isLoading: Boolean = false,
    val notifications: List<AppNotification> = emptyList(),
    val error: String? = null,
)

class NotificationViewModel(
    private val getNotificationsUseCase: GetNotificationsUseCase,
    private val markNotificationReadUseCase: MarkNotificationReadUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(NotificationUiState())
    val uiState: StateFlow<NotificationUiState> = _uiState

    init {
        loadNotifications()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = getNotificationsUseCase()) {
                is ApiResult.Success -> _uiState.update { it.copy(notifications = result.data, isLoading = false) }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
            }
        }
    }

    fun markAsRead(id: String) {
        viewModelScope.launch {
            markNotificationReadUseCase(id)
            _uiState.update { state ->
                state.copy(
                    notifications = state.notifications.map { n ->
                        if (n.id == id) n.copy(isRead = true) else n
                    }
                )
            }
        }
    }
}
