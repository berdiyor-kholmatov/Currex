package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class TopBankExchangeRateListDTO(
    val items: List<TopBankExchangeRateDTO> = emptyList()
)
