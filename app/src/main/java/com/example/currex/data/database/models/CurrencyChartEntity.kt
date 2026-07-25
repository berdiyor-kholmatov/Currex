package com.example.currex.data.database.models

data class CurrencyChartEntity(
    val currency: String = "",
    val range: String = "",
    val points: List<CurrencyChartPointEntity> = emptyList()
)
