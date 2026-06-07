package com.example.carecollar_mobile.presentation.pet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.model.Pet
import com.example.carecollar_mobile.domain.usecase.DeletePetUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetsUseCase
import com.example.carecollar_mobile.util.ApiResult
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PetListUiState(
    val isLoading: Boolean = false,
    val pets: List<Pet> = emptyList(),
    val error: String? = null,
)

sealed interface PetListEvent {
    data class NavigateToDetail(val petId: String) : PetListEvent
    data object NavigateToAdd : PetListEvent
}

class PetListViewModel(
    private val getPetsUseCase: GetPetsUseCase,
    private val deletePetUseCase: DeletePetUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PetListUiState())
    val uiState: StateFlow<PetListUiState> = _uiState

    private val _events = Channel<PetListEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        loadPets()
    }

    fun loadPets() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = getPetsUseCase()) {
                is ApiResult.Success -> _uiState.update { it.copy(pets = result.data, isLoading = false) }
                is ApiResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
            }
        }
    }

    fun deletePet(id: String) {
        viewModelScope.launch {
            when (deletePetUseCase(id)) {
                is ApiResult.Success -> loadPets()
                is ApiResult.Error -> _uiState.update { it.copy(error = "Failed to delete pet") }
            }
        }
    }

    fun onPetClick(petId: String) {
        viewModelScope.launch { _events.send(PetListEvent.NavigateToDetail(petId)) }
    }

    fun onAddClick() {
        viewModelScope.launch { _events.send(PetListEvent.NavigateToAdd) }
    }
}
