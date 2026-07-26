package com.example.currex.repository

import com.example.currex.domain.models.Gold

interface GoldRepositoryInterface {
    suspend fun getGoldInfo(): List<Gold>
}
