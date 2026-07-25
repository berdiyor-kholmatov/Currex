package com.example.currex.domain.models

data class BankExchangeOffer(
    val bankId: Int = 0,
    val bankName: String = "",
    val bankLogo: String = "",
    val buy: Double = 0.0,
    val sell: Double = 0.0,
    val phone: String = "",
    val website: String = "",
    val address: String = ""
)
