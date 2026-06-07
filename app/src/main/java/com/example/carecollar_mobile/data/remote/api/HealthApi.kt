package com.example.carecollar_mobile.data.remote.api

import com.example.carecollar_mobile.data.remote.dto.HealthHistoryResponse
import com.example.carecollar_mobile.data.remote.dto.LatestHealthResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface HealthApi {

    @GET("api/health/latest/{collarId}")
    suspend fun getLatest(@Path("collarId") collarId: String): Response<LatestHealthResponse>

    @GET("api/health/history/{collarId}")
    suspend fun getHistory(
        @Path("collarId") collarId: String,
        @Query("from") from: String,
        @Query("to") to: String,
        @Query("bucketMinutes") bucketMinutes: Int = 5,
    ): Response<List<HealthHistoryResponse>>
}
