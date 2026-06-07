package com.example.carecollar_mobile.domain.usecase

import com.example.carecollar_mobile.domain.repository.CollarRepository

class BindCollarBySerialUseCase(private val repository: CollarRepository) {
    suspend operator fun invoke(petId: String, serialNumber: String) =
        repository.bindCollarBySerial(petId, serialNumber)
}
