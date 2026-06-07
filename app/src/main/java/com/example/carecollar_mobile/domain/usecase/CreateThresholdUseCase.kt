package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.model.MetricType
import com.example.carecollar_mobile.domain.repository.ThresholdRepository

class CreateThresholdUseCase(private val repository: ThresholdRepository) {
    suspend operator fun invoke(petId: String, metricType: MetricType, minValue: Double?, maxValue: Double?, name: String) =
        repository.createThreshold(petId, metricType, minValue, maxValue, name)
}
