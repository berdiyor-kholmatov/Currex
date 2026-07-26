package com.example.currex.data.network

import com.example.currex.data.network.models.BankAtmDTO
import com.example.currex.data.network.models.BankBranchDTO
import com.example.currex.data.network.models.CurrencyChartDTO
import com.example.currex.data.network.models.CurrencyDTO
import com.example.currex.data.network.models.CurrencyDetailsDTO
import com.example.currex.data.network.models.GoldDTO
import com.example.currex.data.network.models.TopBankExchangeRateDTO

interface NetworkSourceInterface {

    suspend fun getCurrencyList(): List<CurrencyDTO>//https://currency.nanosoft.uz/api/v1/mobile/currencies?limit=100&offset=0

    suspend fun getCurrencyDetail(currency: String ,range: String = "100"): CurrencyDetailsDTO//https://currency.nanosoft.uz/api/v1/mobile/currencies/USD?range=all

    suspend fun getCurrencyChart(currency: String ,range: String) : CurrencyChartDTO//https://currency.nanosoft.uz/api/v1/mobile/currencies/USD/chart?range=all
    //Chart davri. Qabul qilinadigan qiymatlar: week|1w|7d, month|1m|30d, 6m|6month|180d, 1y|year|365d, all. Noma'lum qiymat all deb qabul qilinadi.
    suspend fun getTopBanks(currencyList: List<String>) : TopBankExchangeRateDTO//https://currency.nanosoft.uz/api/v1/mobile/top-banks?currencies=USD%2CEUR
    //input : USD,EUR
    suspend fun getGoldInfo(): List<GoldDTO>//https://currency.nanosoft.uz/api/v1/mobile/gold

    suspend fun getBranches(
        region: String = "",
        bank: String = "",
        limit: Int = 100,
        offset: Int = 0
    ): List<BankBranchDTO>//https://currency.nanosoft.uz/api/v1/mobile/branches?region=region&bank=banknomi&limit=100&offset=0

    suspend fun getNearestBranches(
        latitude: Double,
        longitude: Double,
        limit: Int = 10
    ): List<BankBranchDTO>//https://currency.nanosoft.uz/api/v1/mobile/branches/nearest?lat=41.311081&lng=69.240562&limit=10

    suspend fun getBranchesById(bankId: Int): List<BankBranchDTO>//https://currency.nanosoft.uz/api/v1/mobile/banks/1/branches

    suspend fun getAtms(
        limit: Int = 100,
        offset: Int = 0
    ): List<BankAtmDTO>//https://currency.nanosoft.uz/api/v1/mobile/atms?limit=100&offset=0

    suspend fun getAtmsNearest(
        latitude: Double,
        longitude: Double,
        limit: Int = 10
    ): List<BankAtmDTO>//https://currency.nanosoft.uz/api/v1/mobile/atms/nearest?lat=41.311081&lng=69.240562&limit=10

    suspend fun getAtmsByBankId(bankId: Int): List<BankAtmDTO>//https://currency.nanosoft.uz/api/v1/mobile/banks/2/atms

}
