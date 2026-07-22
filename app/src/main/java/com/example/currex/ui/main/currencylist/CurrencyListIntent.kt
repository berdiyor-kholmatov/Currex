package com.example.currex.ui.main.currencylist

sealed class CurrencyListIntent {
    data class CurrencyPressed(val id: Int): CurrencyListIntent()
}