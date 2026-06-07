package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.HealthRepository

class GetLatestHealthUseCase(private val repository: HealthRepository) {
    suspend operator fun invoke(collarId: String) = repository.getLatest(collarId)
}
