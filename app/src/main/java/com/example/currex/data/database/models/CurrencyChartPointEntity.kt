package com.example.currex.data.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "currency_chart_points")
data class CurrencyChartPointEntity(
    @PrimaryKey(autoGenerate = false)
    val date: String = "",
    val price: Double = 0.0
)
