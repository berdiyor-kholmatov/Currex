package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class BankExchangeOfferDTO(
    val bankId: Int = 0,
    val bankName: String = "",
    val bankLogo: String = "",
    val buy: Double = 0.0,
    val sell: Double = 0.0,
    val phone: String = "",
    val website: String = "",
    val address: String = ""
)
