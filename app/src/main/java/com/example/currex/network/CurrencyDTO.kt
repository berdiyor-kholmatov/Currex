package com.example.currex.network

import kotlinx.serialization.Serializable

@Serializable
data class CurrencyDTO (
    val code: String,
    val currency: String,
    val date: String,
    val diff: Int,
    val flagUrl: String,
    val nameEn: String,
    val nameRu: String,
    val nameUz: String,
    val price: Double,
    val trend: String
)