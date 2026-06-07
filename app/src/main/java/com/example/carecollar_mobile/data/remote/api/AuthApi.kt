package com.example.carecollar_mobile.data.remote.api

import com.example.carecollar_mobile.data.remote.dto.LoginRequest
import com.example.carecollar_mobile.data.remote.dto.RegisterRequest
import com.example.carecollar_mobile.data.remote.dto.TokenResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST

interface AuthApi {

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<TokenResponseDto>

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<TokenResponseDto>

    @DELETE("api/auth/me")
    suspend fun deleteAccount(): Response<Unit>
}
