package com.example.carecollar_mobile.domain.repository

import com.example.carecollar_mobile.util.ApiResult

interface AuthRepository {
    suspend fun login(email: String, password: String): ApiResult<Unit>
    suspend fun register(email: String, password: String): ApiResult<Unit>
    suspend fun logout()
    suspend fun getSavedToken(): String?
}
