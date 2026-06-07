package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.AuthRepository

class GetSavedTokenUseCase(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(): String? = repository.getSavedToken()
}
