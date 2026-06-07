package com.example.carecollar_mobile.data.remote.api

import com.example.carecollar_mobile.data.remote.dto.CreateThresholdRequest
import com.example.carecollar_mobile.data.remote.dto.ThresholdResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ThresholdApi {

    @GET("api/thresholds/pet/{petId}")
    suspend fun getPetThresholds(@Path("petId") petId: String): Response<List<ThresholdResponse>>

    @POST("api/thresholds")
    suspend fun createThreshold(@Body request: CreateThresholdRequest): Response<ThresholdResponse>

    @DELETE("api/thresholds/{id}")
    suspend fun deleteThreshold(@Path("id") id: String): Response<Unit>
}
