package com.example.currex.domain.models

data class Gold(
    val buyBackDamaged: Int = 0,
    val buyBackIntact: Int = 0,
    val id: Int = 0,
    val sellPrice: Int = 0,
    val sourceDate: String = "",
    val updatedAt: Long = 0,
    val weightGrams: Int = 0
)
