package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.NotificationRepository

class RegisterFcmTokenUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke(token: String) = repository.registerFcmToken(token)
}
