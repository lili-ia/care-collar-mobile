package com.example.carecollar_mobile.data.remote.dto

data class CollarDeviceResponse(
    val id: String,
    val petId: String?,
    val serialNumber: String,
    val lastConnection: String?,
    val batteryLevel: Double,
)

data class BindCollarBySerialRequest(
    val petId: String,
    val serialNumber: String,
)
