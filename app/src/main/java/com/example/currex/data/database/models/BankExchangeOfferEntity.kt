package com.example.currex.data.database.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "bank_exchange_offers", foreignKeys = [
    ForeignKey(
        entity = CurrencyEntity::class,
        parentColumns = ["currencyId"],
        childColumns = ["currencyId"],
        onDelete = ForeignKey.CASCADE
    )
],
    primaryKeys = [
        "currencyId",
        "bankId"
    ]
)
data class BankExchangeOfferEntity(
    val currencyId: String = "",
    val bankId: Int = 0,
    val bankName: String = "",
    val bankLogo: String = "",
    val buy: Double = 0.0,
    val sell: Double = 0.0,
    val phone: String = "",
    val website: String = "",
    val address: String = ""
)
