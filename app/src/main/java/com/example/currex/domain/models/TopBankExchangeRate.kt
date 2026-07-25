package com.example.currex.domain.models

data class TopBankExchangeRate(
    val currency: String = "",
    val nameUz: String = "",
    val nameRu: String = "",
    val nameEn: String = "",
    val flagUrl: String = "",
    val bestBuy: BankExchangeOffer = BankExchangeOffer(),
    val bestSell: BankExchangeOffer = BankExchangeOffer()
)
