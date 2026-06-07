package com.example.carecollar_mobile.domain.model

data class Pet(
    val id: String,
    val name: String,
    val species: Species,
    val weightKg: Double,
    val breed: String?,
    val dateOfBirth: String,
)
