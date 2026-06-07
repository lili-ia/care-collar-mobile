package com.example.carecollar_mobile.domain.model

data class LatestHealth(
    val time: String,
    val heartRateBPM: Double,
    val temperatureCelsius: Double,
    val gpsLatitude: Double,
    val gpsLongitude: Double,
    val activityIndex: Double?,
)
