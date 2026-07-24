package com.example.currex.repository

import com.example.currex.domain.Currency
import kotlinx.coroutines.flow.Flow

interface CurrexRepositoryInterface {

    fun observeCurrencies(): Flow<List<Currency>>


}