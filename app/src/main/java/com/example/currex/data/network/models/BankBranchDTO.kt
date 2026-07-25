package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class BankBranchDTO(
    val id: Int = 0, val code: String = "", val type: Int = 0, val bankId: Int = 0,
    val bankName: String = "", val name: String = "", val address: String = "", val region: String = "",
    val district: String = "", val city: String = "", val inn: String = "", val website: String = "",
    val latitude: Double = 0.0, val longitude: Double = 0.0, val openedDate: String = "",
    val modifiedDate: String = "", val distanceKm: Double = 0.0
)
