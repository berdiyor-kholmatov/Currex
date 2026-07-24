package com.example.currex.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "currencies")
data class CurrencyEntity(
    val code: String,
    @PrimaryKey(autoGenerate = false)
    val currencyId: String,
    val date: String,
    val diff: Int,
    val flagUrl: String,
    val nameEn: String,
    val nameRu: String,
    val nameUz: String,
    val price: Double,
    val trend: String
)

