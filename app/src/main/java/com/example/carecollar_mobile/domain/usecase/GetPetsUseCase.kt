package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.PetRepository

class GetPetsUseCase(private val repository: PetRepository) {
    suspend operator fun invoke() = repository.getPets()
}
