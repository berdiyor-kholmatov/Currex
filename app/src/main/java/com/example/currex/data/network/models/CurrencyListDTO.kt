package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class CurrencyListDTO(
    val items: List<CurrencyDTO> = emptyList()
)
