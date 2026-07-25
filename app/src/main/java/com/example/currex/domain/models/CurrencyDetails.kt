package com.example.currex.domain.models

data class CurrencyDetails(
    val currency: Currency = Currency(),
    val chart: List<CurrencyChartPoint> = emptyList(),
    val banks: List<BankExchangeOffer> = emptyList()
)
