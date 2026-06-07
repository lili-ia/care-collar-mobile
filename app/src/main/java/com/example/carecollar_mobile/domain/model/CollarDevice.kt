package com.example.carecollar_mobile.domain.model

data class CollarDevice(
    val id: String,
    val petId: String?,
    val serialNumber: String,
    val lastConnection: String?,
    val batteryLevel: Double,
)
