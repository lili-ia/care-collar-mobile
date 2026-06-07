package com.example.carecollar_mobile.domain.repository

import com.example.carecollar_mobile.domain.model.AppNotification
import com.example.carecollar_mobile.util.ApiResult

interface NotificationRepository {
    suspend fun getAll(): ApiResult<List<AppNotification>>
    suspend fun markAsRead(id: String): ApiResult<Unit>
    suspend fun registerFcmToken(token: String): ApiResult<Unit>
}
