package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.PetRepository

class DeletePetUseCase(private val repository: PetRepository) {
    suspend operator fun invoke(id: String) = repository.deletePet(id)
}
