package com.example.carecollar_mobile.presentation.collar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.model.CollarDevice
import com.example.carecollar_mobile.domain.usecase.BindCollarBySerialUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetCollarsUseCase
import com.example.carecollar_mobile.util.ApiResult
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CollarUiState(
    val isLoading: Boolean = false,
    val collars: List<CollarDevice> = emptyList(),
    val error: String? = null,
)

sealed interface CollarEvent {
    data object BindSuccess : CollarEvent
}

class CollarViewModel(
    private val getPetCollarsUseCase: GetPetCollarsUseCase,
    private val bindCollarBySerialUseCase: BindCollarBySerialUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CollarUiState())
    val uiState: StateFlow<CollarUiState> = _uiState

    private val _events = Channel<CollarEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun loadCollars(petId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = getPetCollarsUseCase(petId)) {
                is ApiResult.Success -> _uiState.update { it.copy(collars = result.data, isLoading = false) }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
            }
        }
    }

    fun bindCollar(petId: String, serialNumber: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = bindCollarBySerialUseCase(petId, serialNumber)) {
                is ApiResult.Success -> {
                    _events.send(CollarEvent.BindSuccess)
                    loadCollars(petId)
                }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
            }
        }
    }
}
