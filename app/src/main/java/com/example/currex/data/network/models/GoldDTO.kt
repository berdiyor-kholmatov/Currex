package com.example.currex.data.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GoldDTO(
    @SerialName("buy_back_damaged") val buyBackDamaged: Int = 0,
    @SerialName("buy_back_intact") val buyBackIntact: Int = 0,
    val id: Int = 0,
    @SerialName("sell_price") val sellPrice: Int = 0,
    @SerialName("source_date") val sourceDate: String = "",
    @SerialName("updated_at") val updatedAt: Long = 0,
    @SerialName("weight_grams") val weightGrams: Int = 0
)
