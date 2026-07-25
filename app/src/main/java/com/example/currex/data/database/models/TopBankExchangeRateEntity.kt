package com.example.currex.data.database.models

data class TopBankExchangeRateEntity(
    val currency: String = "",
    val nameUz: String = "",
    val nameRu: String = "",
    val nameEn: String = "",
    val flagUrl: String = "",
    val bestBuy: BankExchangeOfferEntity = BankExchangeOfferEntity(),
    val bestSell: BankExchangeOfferEntity = BankExchangeOfferEntity()
)
