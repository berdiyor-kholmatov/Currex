package com.example.currex.data.database.models

import androidx.room.Embedded
import androidx.room.Relation

data class CurrencyDetailsRelation(
    @Embedded val currency: CurrencyEntity,
    @Relation(
        parentColumn = "currencyId",
        entityColumn = "currencyId"
    )
    val banks: List<BankExchangeOfferEntity> = emptyList()
)
