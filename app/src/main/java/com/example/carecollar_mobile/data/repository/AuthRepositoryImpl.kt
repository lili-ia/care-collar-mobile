package com.example.carecollar_mobile.data.repository

import com.example.carecollar_mobile.data.local.TokenDataStore
import com.example.carecollar_mobile.data.remote.api.AuthApi
import com.example.carecollar_mobile.data.remote.dto.LoginRequest
import com.example.carecollar_mobile.data.remote.dto.RegisterRequest
import com.example.carecollar_mobile.domain.repository.AuthRepository
import com.example.carecollar_mobile.util.ApiResult

class AuthRepositoryImpl(
    private val authApi: AuthApi,
    private val tokenDataStore: TokenDataStore,
) : AuthRepository {

    override suspend fun login(email: String, password: String): ApiResult<Unit> =
        runCatching {
            val response = authApi.login(LoginRequest(email, password))
            if (response.isSuccessful) {
                val body = response.body() ?: return ApiResult.Error("Empty token", response.code())
                tokenDataStore.saveToken(body.token)
                ApiResult.Success(Unit)
            } else {
                ApiResult.Error(httpErrorMessage(response.code()), response.code())
            }
        }.getOrElse { ApiResult.Error(it.message ?: "Network error") }

    override suspend fun register(email: String, password: String): ApiResult<Unit> =
        runCatching {
            val response = authApi.register(RegisterRequest(email, password))
            if (response.isSuccessful) {
                val body = response.body() ?: return ApiResult.Error("Empty token", response.code())
                tokenDataStore.saveToken(body.token)
                ApiResult.Success(Unit)
            } else {
                ApiResult.Error(httpErrorMessage(response.code()), response.code())
            }
        }.getOrElse { ApiResult.Error(it.message ?: "Network error") }

    override suspend fun logout() = tokenDataStore.clearToken()

    override suspend fun getSavedToken(): String? = tokenDataStore.getToken()

    private fun httpErrorMessage(code: Int) = when (code) {
        401 -> "Invalid email or password"
        409 -> "An account with this email already exists"
        else -> "Server error ($code)"
    }
}
