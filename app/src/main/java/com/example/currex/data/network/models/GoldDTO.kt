package com.example.currex.data.network.models

data class GoldDTO(
    val buyBackDamaged: Int = 0,
    val buyBackIntact: Int = 0,
    val id: Int = 0,
    val sellPrice: Int = 0,
    val sourceDate: String = "",
    val updatedAt: Int = 0,
    val weightGrams: Int = 0
)
