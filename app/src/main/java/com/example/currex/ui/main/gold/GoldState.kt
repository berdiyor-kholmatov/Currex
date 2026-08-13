package com.example.currex.ui.main.gold

import com.example.currex.domain.models.Gold

data class GoldState(
    val gold: List<Gold> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
