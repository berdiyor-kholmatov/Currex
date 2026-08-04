package com.example.currex.ui.main.currencylist

sealed class CurrencyListEffect {
    data class NavigateToCurrencyDetail(val currency: String) : CurrencyListEffect()
}
