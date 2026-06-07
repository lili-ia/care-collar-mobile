package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.AuthRepository
import com.example.carecollar_mobile.util.ApiResult

class RegisterUseCase(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(email: String, password: String): ApiResult<Unit> =
        repository.register(email, password)
}
