package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class BankAtmListDTO(
    val items: List<BankAtmDTO> = emptyList()
)
