package com.example.carecollar_mobile.data.remote.api

import com.example.carecollar_mobile.data.remote.dto.BindCollarBySerialRequest
import com.example.carecollar_mobile.data.remote.dto.CollarDeviceResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CollarApi {

    @GET("api/collars/pet/{petId}")
    suspend fun getPetCollars(@Path("petId") petId: String): Response<List<CollarDeviceResponse>>

    @POST("api/collars/bind-by-serial")
    suspend fun bindCollarBySerial(@Body request: BindCollarBySerialRequest): Response<Unit>
}
