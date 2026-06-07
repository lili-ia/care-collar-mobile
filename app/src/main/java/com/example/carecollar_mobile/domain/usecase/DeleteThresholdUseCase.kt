package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.ThresholdRepository

class DeleteThresholdUseCase(private val repository: ThresholdRepository) {
    suspend operator fun invoke(id: String) = repository.deleteThreshold(id)
}
