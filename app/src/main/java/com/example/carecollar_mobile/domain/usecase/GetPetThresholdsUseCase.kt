package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.ThresholdRepository

class GetPetThresholdsUseCase(private val repository: ThresholdRepository) {
    suspend operator fun invoke(petId: String) = repository.getPetThresholds(petId)
}
