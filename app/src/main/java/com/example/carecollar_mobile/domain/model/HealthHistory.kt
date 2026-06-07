package com.example.carecollar_mobile.domain.model

data class HealthHistory(
    val timeBucket: String,
    val avgHeartRate: Double,
    val avgTemperature: Double,
    val avgLatitude: Double,
    val avgLongitude: Double,
)
