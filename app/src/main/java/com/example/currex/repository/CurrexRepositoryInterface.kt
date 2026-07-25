package com.example.currex.repository

import com.example.currex.domain.models.Currency
import kotlinx.coroutines.flow.Flow

interface CurrexRepositoryInterface {

    fun observeCurrencies(): Flow<List<Currency>>


}