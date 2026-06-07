package com.example.carecollar_mobile.domain.model

enum class Species(val value: Int) {
    Unknown(0), Dog(1), Cat(2);

    companion object {
        fun fromInt(value: Int) = entries.firstOrNull { it.value == value } ?: Unknown
    }
}
