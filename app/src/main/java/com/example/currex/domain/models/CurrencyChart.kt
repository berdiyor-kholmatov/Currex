package com.example.currex.domain.models

data class CurrencyChart(
    val currency: String = "",
    val range: String = "",
    val points: List<CurrencyChartPoint> = emptyList()
)
