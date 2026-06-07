package com.example.carecollar_mobile.data.remote.dto

data class ThresholdResponse(
    val id: String,
    val petId: String,
    val metricType: Int,
    val minValue: Double?,
    val maxValue: Double?,
    val thresholdName: String,
)

data class CreateThresholdRequest(
    val petId: String,
    val metricType: Int,
    val minValue: Double?,
    val maxValue: Double?,
    val thresholdName: String,
)
