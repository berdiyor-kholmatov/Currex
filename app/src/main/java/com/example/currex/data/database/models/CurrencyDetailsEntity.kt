package com.example.currex.data.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "currencyDetail")
data class CurrencyDetailsEntity(
    @PrimaryKey(autoGenerate = false)
    val currencyId: String,
    val currency: CurrencyEntity = CurrencyEntity(),
    val chart: List<CurrencyChartPointEntity> = emptyList(),
    val banks: List<BankExchangeOfferEntity> = emptyList()
)
