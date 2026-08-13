package com.example.currex.repository

import com.example.currex.data.common.RangeTypes
import com.example.currex.domain.models.Currency
import com.example.currex.domain.models.CurrencyChart
import com.example.currex.domain.models.CurrencyDetails
import kotlinx.coroutines.flow.Flow
import java.time.Instant

interface CurrencyRepositoryInterface {

    fun observeCurrencies(): Flow<List<Currency>>

    fun observeLastSyncTime(): Flow<Instant?>

    fun observeCurrencyDetail(
        currency: String,
        range: String = RangeTypes.oneWeek
    ): Flow<CurrencyDetails>

    suspend fun getCurrencyChart(
        currency: String,
        range: String = RangeTypes.oneWeek
    ): CurrencyChart

    suspend fun refreshCurrencyList()
    suspend fun refreshCurrencyListManual()
}
