package com.example.currex.data.database.models

data class CurrencyDetailsEntity(
    val currency: CurrencyEntity = CurrencyEntity(),
    val chart: List<CurrencyChartPointEntity> = emptyList(),
    val banks: List<BankExchangeOfferEntity> = emptyList()
)
