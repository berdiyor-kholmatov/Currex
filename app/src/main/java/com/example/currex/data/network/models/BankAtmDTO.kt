package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class BankAtmDTO(
    val id: Int = 0, val cbuId: Int = 0, val bankId: Int = 0, val bankName: String = "",
    val branchName: String = "", val branchCode: String = "", val terminalCode: String = "",
    val merchantCode: String = "", val locationType: String = "", val processingCenter: String = "",
    val paymentSystems: String = "", val functionality: String = "", val address: String = "",
    val region: String = "", val phone: String = "", val latitude: Double = 0.0,
    val longitude: Double = 0.0, val distanceKm: Double = 0.0
)
