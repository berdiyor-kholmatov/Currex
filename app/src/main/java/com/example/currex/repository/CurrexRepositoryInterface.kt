package com.example.currex.repository

import com.example.currex.domain.Currency

interface CurrexRepositoryInterface {

    suspend fun getCurrencies(): List<Currency>

}