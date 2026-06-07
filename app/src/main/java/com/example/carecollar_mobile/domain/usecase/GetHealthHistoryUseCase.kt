package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.HealthRepository

class GetHealthHistoryUseCase(private val repository: HealthRepository) {
    suspend operator fun invoke(collarId: String, from: String, to: String, bucketMinutes: Int = 5) =
        repository.getHistory(collarId, from, to, bucketMinutes)
}
