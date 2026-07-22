package com.example.currex.network

import kotlinx.serialization.Serializable

@Serializable
data class CurrencyDTO (
    val id: Int,
    val Ccy: String,
    val CcyNm_EN: String,
    val CcyNm_RU: String,
    val CcyNm_UZ: String,
    val CcyNm_UZC: String,
    val Rate: String,
    val Diff: String,
    val Date: String,
)