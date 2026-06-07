package com.example.carecollar_mobile.presentation.threshold

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.model.HealthThreshold
import com.example.carecollar_mobile.domain.model.MetricType
import com.example.carecollar_mobile.domain.usecase.CreateThresholdUseCase
import com.example.carecollar_mobile.domain.usecase.DeleteThresholdUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetThresholdsUseCase
import com.example.carecollar_mobile.util.ApiResult
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ThresholdUiState(
    val isLoading: Boolean = false,
    val thresholds: List<HealthThreshold> = emptyList(),
    val error: String? = null,
)

sealed interface ThresholdEvent {
    data object Created : ThresholdEvent
}

class ThresholdViewModel(
    private val getPetThresholdsUseCase: GetPetThresholdsUseCase,
    private val createThresholdUseCase: CreateThresholdUseCase,
    private val deleteThresholdUseCase: DeleteThresholdUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ThresholdUiState())
    val uiState: StateFlow<ThresholdUiState> = _uiState

    private val _events = Channel<ThresholdEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun loadThresholds(petId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = getPetThresholdsUseCase(petId)) {
                is ApiResult.Success -> _uiState.update { it.copy(thresholds = result.data, isLoading = false) }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
            }
        }
    }

    fun createThreshold(petId: String, metricType: MetricType, minValue: Double?, maxValue: Double?, name: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = createThresholdUseCase(petId, metricType, minValue, maxValue, name)) {
                is ApiResult.Success -> {
                    _events.send(ThresholdEvent.Created)
                    loadThresholds(petId)
                }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
            }
        }
    }

    fun deleteThreshold(id: String, petId: String) {
        viewModelScope.launch {
            when (deleteThresholdUseCase(id)) {
                is ApiResult.Success -> loadThresholds(petId)
                is ApiResult.Error -> _uiState.update { it.copy(error = "Failed to delete threshold") }
            }
        }
    }
}
