package com.example.carecollar_mobile.presentation.pet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.model.Species
import com.example.carecollar_mobile.domain.usecase.CreatePetUseCase
import com.example.carecollar_mobile.domain.usecase.UpdatePetUseCase
import com.example.carecollar_mobile.util.ApiResult
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AddEditPetUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
)

sealed interface AddEditPetEvent {
    data object Success : AddEditPetEvent
}

class AddEditPetViewModel(
    private val createPetUseCase: CreatePetUseCase,
    private val updatePetUseCase: UpdatePetUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddEditPetUiState())
    val uiState: StateFlow<AddEditPetUiState> = _uiState

    private val _events = Channel<AddEditPetEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun createPet(name: String, species: Species, weightKg: Double, breed: String?, dateOfBirth: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = createPetUseCase(name, species, weightKg, breed, dateOfBirth)) {
                is ApiResult.Success -> _events.send(AddEditPetEvent.Success)
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message) }
            }
            _uiState.update { it.copy(isLoading = false) }
        }
    }

    fun updatePet(id: String, name: String, weightKg: Double, breed: String?) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = updatePetUseCase(id, name, weightKg, breed)) {
                is ApiResult.Success -> _events.send(AddEditPetEvent.Success)
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message) }
            }
            _uiState.update { it.copy(isLoading = false) }
        }
    }

    fun clearError() = _uiState.update { it.copy(error = null) }
}
