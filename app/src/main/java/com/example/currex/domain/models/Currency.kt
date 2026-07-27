package com.example.currex.domain.models

data class Currency(
    val code: String = "",
    val currency: String = "",
    val date: String = "",
    val diff: Double = 0.0,
    val flagUrl: String = "",
    val nameEn: String = "",
    val nameRu: String = "",
    val nameUz: String = "",
    val price: Double = 0.0,
    val trend: String = ""
)
