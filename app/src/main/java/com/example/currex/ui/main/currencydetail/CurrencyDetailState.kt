package com.example.currex.ui.main.currencydetail

import com.example.currex.domain.models.BankExchangeOffer
import com.example.currex.domain.models.Currency
import com.example.currex.domain.models.CurrencyChartPoint
import com.example.currex.domain.models.TopBankExchangeRate

data class CurrencyDetailState (
    val currency: Currency = Currency(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val chart: List<CurrencyChartPoint> = emptyList(),
    val banks: List<BankExchangeOffer> = emptyList(),
    val topBankExchangeRate: TopBankExchangeRate = TopBankExchangeRate(),
)

