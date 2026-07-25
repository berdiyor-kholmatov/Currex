package com.example.currex.ui.main.currencylist

import com.example.currex.domain.models.Currency

data class CurrencyListState(
    val currencies: List<Currency> = emptyList()
)
