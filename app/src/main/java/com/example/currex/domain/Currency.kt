package com.example.currex.domain

data class Currency(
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