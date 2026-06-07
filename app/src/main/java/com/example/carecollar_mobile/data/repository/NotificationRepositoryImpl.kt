package com.example.carecollar_mobile.data.repository

import com.example.carecollar_mobile.data.remote.api.NotificationApi
import com.example.carecollar_mobile.data.remote.dto.FcmTokenRequest
import com.example.carecollar_mobile.data.remote.dto.NotificationResponse
import com.example.carecollar_mobile.domain.model.AppNotification
import com.example.carecollar_mobile.domain.repository.NotificationRepository
import com.example.carecollar_mobile.util.ApiResult

class NotificationRepositoryImpl(private val api: NotificationApi) : NotificationRepository {

    override suspend fun getAll(): ApiResult<List<AppNotification>> = safeCall {
        api.getAll().let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.map { it.toDomain() })
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun markAsRead(id: String): ApiResult<Unit> = safeCall {
        api.markAsRead(id).let { r ->
            if (r.isSuccessful) ApiResult.Success(Unit)
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun registerFcmToken(token: String): ApiResult<Unit> = safeCall {
        api.registerFcmToken(FcmTokenRequest(token)).let { r ->
            if (r.isSuccessful) ApiResult.Success(Unit)
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    private fun NotificationResponse.toDomain() = AppNotification(
        id = id,
        title = title,
        message = message,
        createdAt = createdAt,
        isRead = isRead,
    )

    private suspend fun <T> safeCall(block: suspend () -> ApiResult<T>): ApiResult<T> =
        runCatching { block() }.getOrElse { ApiResult.Error(it.message ?: "Network error") }
}
