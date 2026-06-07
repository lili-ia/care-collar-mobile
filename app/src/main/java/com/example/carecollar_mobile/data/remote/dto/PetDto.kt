package com.example.carecollar_mobile.data.remote.dto

data class PetResponse(
    val id: String,
    val name: String,
    val species: Int,
    val weightKg: Double,
    val breed: String?,
    val dateOfBirth: String,
)

data class CreatePetRequest(
    val name: String,
    val species: Int,
    val weightKg: Double,
    val breed: String?,
    val dateOfBirth: String,
)

data class UpdatePetRequest(
    val name: String,
    val weightKg: Double,
    val breed: String?,
)
