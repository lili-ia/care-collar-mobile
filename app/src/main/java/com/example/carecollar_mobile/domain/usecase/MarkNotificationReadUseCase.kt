package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.NotificationRepository

class MarkNotificationReadUseCase(private val repository: NotificationRepository) {
    suspend operator fun invoke(id: String) = repository.markAsRead(id)
}
