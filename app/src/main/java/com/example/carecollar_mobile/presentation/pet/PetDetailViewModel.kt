package com.example.carecollar_mobile.presentation.pet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carecollar_mobile.domain.model.CollarDevice
import com.example.carecollar_mobile.domain.model.LatestHealth
import com.example.carecollar_mobile.domain.model.Pet
import com.example.carecollar_mobile.domain.usecase.GetLatestHealthUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetByIdUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetCollarsUseCase
import com.example.carecollar_mobile.util.ApiResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PetDetailUiState(
    val isLoading: Boolean = false,
    val pet: Pet? = null,
    val collars: List<CollarDevice> = emptyList(),
    val latestHealth: LatestHealth? = null,
    val error: String? = null,
)

class PetDetailViewModel(
    private val getPetByIdUseCase: GetPetByIdUseCase,
    private val getPetCollarsUseCase: GetPetCollarsUseCase,
    private val getLatestHealthUseCase: GetLatestHealthUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PetDetailUiState())
    val uiState: StateFlow<PetDetailUiState> = _uiState

    fun load(petId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            when (val petResult = getPetByIdUseCase(petId)) {
                is ApiResult.Success -> {
                    _uiState.update { it.copy(pet = petResult.data) }
                    loadCollarsAndHealth(petId)
                }
                is ApiResult.Error -> _uiState.update { it.copy(error = petResult.message, isLoading = false) }
            }
        }
    }

    private suspend fun loadCollarsAndHealth(petId: String) {
        when (val collarsResult = getPetCollarsUseCase(petId)) {
            is ApiResult.Success -> {
                val collars = collarsResult.data
                _uiState.update { it.copy(collars = collars) }
                collars.firstOrNull()?.let { collar ->
                    when (val healthResult = getLatestHealthUseCase(collar.id)) {
                        is ApiResult.Success -> _uiState.update { it.copy(latestHealth = healthResult.data) }
                        is ApiResult.Error -> Unit
                    }
                }
            }
            is ApiResult.Error -> Unit
        }
        _uiState.update { it.copy(isLoading = false) }
    }
}
