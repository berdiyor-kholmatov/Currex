package com.example.currex.data.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bank_branches")
data class BankBranchEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int = 0, val code: String = "", val type: Int = 0, val bankId: Int = 0,
    val bankName: String = "", val name: String = "", val address: String = "", val region: String = "",
    val district: String = "", val city: String = "", val inn: String = "", val website: String = "",
    val latitude: Double = 0.0, val longitude: Double = 0.0, val openedDate: String = "",
    val modifiedDate: String = "", val distanceKm: Double = 0.0
)
