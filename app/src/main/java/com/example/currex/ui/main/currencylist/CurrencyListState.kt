package com.example.currex.ui.main.currencylist

import com.example.currex.domain.models.Currency
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

data class CurrencyListState @OptIn(ExperimentalTime::class) constructor(
    val currencies: List<Currency> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val refreshing: Boolean = false,
    val lastRefresh: java.time.Instant? = null,
) {
    val filteredCurrencies: List<Currency>
        get() {
            val query = searchQuery.trim()
            if (query.isEmpty()) return currencies

            return currencies.filter { currency ->
                currency.code.contains(query, ignoreCase = true) ||
                    currency.currency.contains(query, ignoreCase = true) ||
                    currency.nameUz.contains(query, ignoreCase = true) ||
                    currency.nameEn.contains(query, ignoreCase = true) ||
                    currency.nameRu.contains(query, ignoreCase = true)
            }
        }
}
