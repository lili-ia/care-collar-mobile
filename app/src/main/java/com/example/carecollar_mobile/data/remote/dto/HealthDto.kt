package com.example.carecollar_mobile.data.remote.dto

data class LatestHealthResponse(
    val time: String,
    val heartRateBPM: Double,
    val temperatureCelsius: Double,
    val gpsLatitude: Double,
    val gpsLongitude: Double,
    val activityIndex: Double?,
)

data class HealthHistoryResponse(
    val timeBucket: String,
    val avgHeartRate: Double,
    val avgTemperature: Double,
    val avgLatitude: Double,
    val avgLongitude: Double,
)
