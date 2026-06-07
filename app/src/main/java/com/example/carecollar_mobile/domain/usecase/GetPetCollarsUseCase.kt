package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.CollarRepository

class GetPetCollarsUseCase(private val repository: CollarRepository) {
    suspend operator fun invoke(petId: String) = repository.getPetCollars(petId)
}
