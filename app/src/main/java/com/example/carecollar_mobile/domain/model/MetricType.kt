package com.example.carecollar_mobile.domain.model

enum class MetricType(val value: Int) {
    Unknown(0), HeartRate(1), Temperature(2);

    companion object {
        fun fromInt(value: Int) = entries.firstOrNull { it.value == value } ?: Unknown
    }
}
