package com.example.carecollar_mobile.data.remote.dto

data class TokenResponseDto(
    val token: String,
    val email: String,
    val isAdmin: Boolean,
)
