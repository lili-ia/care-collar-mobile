package com.example.carecollar_mobile.data.remote.dto

data class NotificationResponse(
    val id: String,
    val title: String,
    val message: String,
    val createdAt: String,
    val isRead: Boolean,
)
