package com.example.currex.ui.main.currencylist

sealed class CurrencyListIntent {
    data class SearchChanged(val query: String) : CurrencyListIntent()
    data class CurrencyPressed(val code: String) : CurrencyListIntent()
    data object RefreshPressed : CurrencyListIntent()
    data object RefreshPulled : CurrencyListIntent()
    data object RetryPressed : CurrencyListIntent()
}
