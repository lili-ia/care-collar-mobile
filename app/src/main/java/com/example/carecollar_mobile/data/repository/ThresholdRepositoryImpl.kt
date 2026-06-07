package com.example.carecollar_mobile.data.repository

import com.example.carecollar_mobile.data.remote.api.ThresholdApi
import com.example.carecollar_mobile.data.remote.dto.CreateThresholdRequest
import com.example.carecollar_mobile.data.remote.dto.ThresholdResponse
import com.example.carecollar_mobile.domain.model.HealthThreshold
import com.example.carecollar_mobile.domain.model.MetricType
import com.example.carecollar_mobile.domain.repository.ThresholdRepository
import com.example.carecollar_mobile.util.ApiResult

class ThresholdRepositoryImpl(private val api: ThresholdApi) : ThresholdRepository {

    override suspend fun getPetThresholds(petId: String): ApiResult<List<HealthThreshold>> = safeCall {
        api.getPetThresholds(petId).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.map { it.toDomain() })
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun createThreshold(petId: String, metricType: MetricType, minValue: Double?, maxValue: Double?, name: String): ApiResult<HealthThreshold> = safeCall {
        val req = CreateThresholdRequest(petId, metricType.value, minValue, maxValue, name)
        api.createThreshold(req).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.toDomain())
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun deleteThreshold(id: String): ApiResult<Unit> = safeCall {
        api.deleteThreshold(id).let { r ->
            if (r.isSuccessful) ApiResult.Success(Unit)
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    private fun ThresholdResponse.toDomain() = HealthThreshold(
        id = id,
        petId = petId,
        metricType = MetricType.fromInt(metricType),
        minValue = minValue,
        maxValue = maxValue,
        thresholdName = thresholdName,
    )

    private suspend fun <T> safeCall(block: suspend () -> ApiResult<T>): ApiResult<T> =
        runCatching { block() }.getOrElse { ApiResult.Error(it.message ?: "Network error") }
}
