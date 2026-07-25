package com.example.currex.data.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bank_atms")
data class BankAtmEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int = 0, val cbuId: Int = 0, val bankId: Int = 0, val bankName: String = "",
    val branchName: String = "", val branchCode: String = "", val terminalCode: String = "",
    val merchantCode: String = "", val locationType: String = "", val processingCenter: String = "",
    val paymentSystems: String = "", val functionality: String = "", val address: String = "",
    val region: String = "", val phone: String = "", val latitude: Double = 0.0,
    val longitude: Double = 0.0, val distanceKm: Double = 0.0
)
