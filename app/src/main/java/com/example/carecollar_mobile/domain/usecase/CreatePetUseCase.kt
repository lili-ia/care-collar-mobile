package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.model.Species
import com.example.carecollar_mobile.domain.repository.PetRepository

class CreatePetUseCase(private val repository: PetRepository) {
    suspend operator fun invoke(name: String, species: Species, weightKg: Double, breed: String?, dateOfBirth: String) =
        repository.createPet(name, species, weightKg, breed, dateOfBirth)
}
