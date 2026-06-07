package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.NotificationRepository

class GetNotificationsUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke() = repository.getAll()
}
