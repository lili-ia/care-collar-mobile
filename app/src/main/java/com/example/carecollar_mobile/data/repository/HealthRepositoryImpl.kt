package com.example.carecollar_mobile.data.repository

import com.example.carecollar_mobile.data.remote.api.HealthApi
import com.example.carecollar_mobile.data.remote.dto.HealthHistoryResponse
import com.example.carecollar_mobile.data.remote.dto.LatestHealthResponse
import com.example.carecollar_mobile.domain.model.HealthHistory
import com.example.carecollar_mobile.domain.model.LatestHealth
import com.example.carecollar_mobile.domain.repository.HealthRepository
import com.example.carecollar_mobile.util.ApiResult

class HealthRepositoryImpl(private val api: HealthApi) : HealthRepository {

    override suspend fun getLatest(collarId: String): ApiResult<LatestHealth> = safeCall {
        api.getLatest(collarId).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.toDomain())
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun getHistory(collarId: String, from: String, to: String, bucketMinutes: Int): ApiResult<List<HealthHistory>> = safeCall {
        api.getHistory(collarId, from, to, bucketMinutes).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.map { it.toDomain() })
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    private fun LatestHealthResponse.toDomain() = LatestHealth(
        time = time,
        heartRateBPM = heartRateBPM,
        temperatureCelsius = temperatureCelsius,
        gpsLatitude = gpsLatitude,
        gpsLongitude = gpsLongitude,
        activityIndex = activityIndex,
    )

    private fun HealthHistoryResponse.toDomain() = HealthHistory(
        timeBucket = timeBucket,
        avgHeartRate = avgHeartRate,
        avgTemperature = avgTemperature,
        avgLatitude = avgLatitude,
        avgLongitude = avgLongitude,
    )

    private suspend fun <T> safeCall(block: suspend () -> ApiResult<T>): ApiResult<T> =
        runCatching { block() }.getOrElse { ApiResult.Error(it.message ?: "Network error") }
}
