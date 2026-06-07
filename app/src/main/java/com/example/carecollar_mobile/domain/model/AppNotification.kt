package com.example.carecollar_mobile.domain.model

data class AppNotification(
    val id: String,
    val title: String,
    val message: String,
    val createdAt: String,
    val isRead: Boolean,
)
