package com.example.carecollar_mobile.domain.repository

import com.example.carecollar_mobile.domain.model.Pet
import com.example.carecollar_mobile.domain.model.Species
import com.example.carecollar_mobile.util.ApiResult

interface PetRepository {
    suspend fun getPets(): ApiResult<List<Pet>>
    suspend fun getPetById(id: String): ApiResult<Pet>
    suspend fun createPet(name: String, species: Species, weightKg: Double, breed: String?, dateOfBirth: String): ApiResult<Pet>
    suspend fun updatePet(id: String, name: String, weightKg: Double, breed: String?): ApiResult<Pet>
    suspend fun deletePet(id: String): ApiResult<Unit>
}
