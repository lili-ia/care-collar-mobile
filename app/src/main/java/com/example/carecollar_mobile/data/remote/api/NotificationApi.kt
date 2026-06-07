package com.example.carecollar_mobile.data.remote.api

import com.example.carecollar_mobile.data.remote.dto.FcmTokenRequest
import com.example.carecollar_mobile.data.remote.dto.NotificationResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface NotificationApi {

    @GET("api/notifications/all")
    suspend fun getAll(): Response<List<NotificationResponse>>

    @PATCH("api/notifications/{id}/read")
    suspend fun markAsRead(@Path("id") id: String): Response<Unit>

    @POST("api/notifications/fcm-token")
    suspend fun registerFcmToken(@Body body: FcmTokenRequest): Response<Unit>
}
