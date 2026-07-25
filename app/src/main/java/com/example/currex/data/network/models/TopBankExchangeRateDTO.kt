package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class TopBankExchangeRateDTO(
    val currency: String = "",
    val nameUz: String = "",
    val nameRu: String = "",
    val nameEn: String = "",
    val flagUrl: String = "",
    val bestBuy: BankExchangeOfferDTO = BankExchangeOfferDTO(),
    val bestSell: BankExchangeOfferDTO = BankExchangeOfferDTO()
)
