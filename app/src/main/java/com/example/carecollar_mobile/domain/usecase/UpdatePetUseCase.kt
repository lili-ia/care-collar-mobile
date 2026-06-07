package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.PetRepository

class UpdatePetUseCase(private val repository: PetRepository) {
    suspend operator fun invoke(id: String, name: String, weightKg: Double, breed: String?) =
        repository.updatePet(id, name, weightKg, breed)
}
