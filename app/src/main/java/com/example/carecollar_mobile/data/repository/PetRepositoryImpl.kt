package com.example.carecollar_mobile.data.repository

import com.example.carecollar_mobile.data.remote.api.PetApi
import com.example.carecollar_mobile.data.remote.dto.CreatePetRequest
import com.example.carecollar_mobile.data.remote.dto.PetResponse
import com.example.carecollar_mobile.data.remote.dto.UpdatePetRequest
import com.example.carecollar_mobile.domain.model.Pet
import com.example.carecollar_mobile.domain.model.Species
import com.example.carecollar_mobile.domain.repository.PetRepository
import com.example.carecollar_mobile.util.ApiResult

class PetRepositoryImpl(private val api: PetApi) : PetRepository {

    override suspend fun getPets(): ApiResult<List<Pet>> = safeCall {
        api.getPets().let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.map { it.toDomain() })
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun getPetById(id: String): ApiResult<Pet> = safeCall {
        api.getPetById(id).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.toDomain())
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun createPet(name: String, species: Species, weightKg: Double, breed: String?, dateOfBirth: String): ApiResult<Pet> = safeCall {
        val req = CreatePetRequest(name, species.value, weightKg, breed, dateOfBirth)
        api.createPet(req).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.toDomain())
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun updatePet(id: String, name: String, weightKg: Double, breed: String?): ApiResult<Pet> = safeCall {
        val req = UpdatePetRequest(name, weightKg, breed)
        api.updatePet(id, req).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.toDomain())
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun deletePet(id: String): ApiResult<Unit> = safeCall {
        api.deletePet(id).let { r ->
            if (r.isSuccessful) ApiResult.Success(Unit)
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    private fun PetResponse.toDomain() = Pet(
        id = id,
        name = name,
        species = Species.fromInt(species),
        weightKg = weightKg,
        breed = breed,
        dateOfBirth = dateOfBirth,
    )

    private suspend fun <T> safeCall(block: suspend () -> ApiResult<T>): ApiResult<T> =
        runCatching { block() }.getOrElse { ApiResult.Error(it.message ?: "Network error") }
}
