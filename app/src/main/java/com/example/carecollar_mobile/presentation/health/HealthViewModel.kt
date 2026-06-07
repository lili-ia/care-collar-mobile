package com.example.carecollar_mobile.presentation.health

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.model.HealthHistory
import com.example.carecollar_mobile.domain.model.LatestHealth
import com.example.carecollar_mobile.domain.usecase.GetHealthHistoryUseCase
import com.example.carecollar_mobile.domain.usecase.GetLatestHealthUseCase
import com.example.carecollar_mobile.util.ApiResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

data class HealthUiState(
    val isLoading: Boolean = false,
    val latest: LatestHealth? = null,
    val history: List<HealthHistory> = emptyList(),
    val error: String? = null,
)

class HealthViewModel(
    private val getLatestHealthUseCase: GetLatestHealthUseCase,
    private val getHealthHistoryUseCase: GetHealthHistoryUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HealthUiState())
    val uiState: StateFlow<HealthUiState> = _uiState

    fun load(collarId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            when (val latestResult = getLatestHealthUseCase(collarId)) {
                is ApiResult.Success -> _uiState.update { it.copy(latest = latestResult.data) }
                is ApiResult.Error -> _uiState.update { it.copy(error = latestResult.message) }
            }

            val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
            val now = System.currentTimeMillis()
            val to = sdf.format(Date(now))
            val from = sdf.format(Date(now - 24 * 3600 * 1000L))

            when (val historyResult = getHealthHistoryUseCase(collarId, from, to)) {
                is ApiResult.Success -> _uiState.update { it.copy(history = historyResult.data) }
                is ApiResult.Error -> Unit
            }

            _uiState.update { it.copy(isLoading = false) }
        }
    }
}
