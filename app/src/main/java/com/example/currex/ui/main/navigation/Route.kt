package com.example.currex.ui.main.navigation

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object CurrencyList : Route

    @Serializable
    data class CurrencyDetail(val currency: String) : Route

    @Serializable
    data object BankList : Route

    @Serializable
    data object ATMList : Route
}
