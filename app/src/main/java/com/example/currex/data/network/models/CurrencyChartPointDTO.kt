package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class CurrencyChartPointDTO(
    val date: String = "",
    val price: Double = 0.0
)
