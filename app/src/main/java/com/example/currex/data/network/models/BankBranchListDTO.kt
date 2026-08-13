package com.example.currex.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class BankBranchListDTO(
    val items: List<BankBranchDTO> = emptyList()
)
