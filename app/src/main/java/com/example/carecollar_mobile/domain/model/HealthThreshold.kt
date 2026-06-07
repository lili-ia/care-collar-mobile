package com.example.carecollar_mobile.domain.model

data class HealthThreshold(
    val id: String,
    val petId: String,
    val metricType: MetricType,
    val minValue: Double?,
    val maxValue: Double?,
    val thresholdName: String,
)
