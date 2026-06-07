package com.example.carecollar_mobile.domain.repository

import com.example.carecollar_mobile.domain.model.HealthHistory
import com.example.carecollar_mobile.domain.model.LatestHealth
import com.example.carecollar_mobile.util.ApiResult

interface HealthRepository {
    suspend fun getLatest(collarId: String): ApiResult<LatestHealth>
    suspend fun getHistory(collarId: String, from: String, to: String, bucketMinutes: Int = 5): ApiResult<List<HealthHistory>>
}
