package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class CurrencyDTO (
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
