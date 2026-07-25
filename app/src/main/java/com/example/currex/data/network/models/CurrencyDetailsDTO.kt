package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class CurrencyDetailsDTO(
    val currency: CurrencyDTO = CurrencyDTO(),
    val chart: List<CurrencyChartPointDTO> = emptyList(),
    val banks: List<BankExchangeOfferDTO> = emptyList()
)
