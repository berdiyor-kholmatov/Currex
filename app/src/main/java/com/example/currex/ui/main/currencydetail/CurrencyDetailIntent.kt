package com.example.currex.ui.main.currencydetail

sealed class CurrencyDetailIntent {
    data object PressedBack : CurrencyDetailIntent()
    data object PressedRefresh : CurrencyDetailIntent()
    data object RetryPressed : CurrencyDetailIntent()
}