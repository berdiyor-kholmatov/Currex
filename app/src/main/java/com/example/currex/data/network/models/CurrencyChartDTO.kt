package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class CurrencyChartDTO(
    val currency: String = "",
    val range: String = "",
    val points: List<CurrencyChartPointDTO> = emptyList()
)
