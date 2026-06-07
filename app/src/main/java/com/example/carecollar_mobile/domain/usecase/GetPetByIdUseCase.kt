package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.PetRepository

class GetPetByIdUseCase(private val repository: PetRepository) {
    suspend operator fun invoke(id: String) = repository.getPetById(id)
}
