package com.example.carecollar_mobile.domain.repository

import com.example.carecollar_mobile.domain.model.HealthThreshold
import com.example.carecollar_mobile.domain.model.MetricType
import com.example.carecollar_mobile.util.ApiResult

interface ThresholdRepository {
    suspend fun getPetThresholds(petId: String): ApiResult<List<HealthThreshold>>
    suspend fun createThreshold(petId: String, metricType: MetricType, minValue: Double?, maxValue: Double?, name: String): ApiResult<HealthThreshold>
    suspend fun deleteThreshold(id: String): ApiResult<Unit>
}
