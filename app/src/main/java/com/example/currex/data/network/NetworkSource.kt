package com.example.currex.data.network

import android.util.Log
import com.example.currex.data.network.models.BankExchangeOfferDTO
import com.example.currex.data.network.models.CurrencyChartDTO
import com.example.currex.data.network.models.CurrencyDTO
import com.example.currex.data.network.models.CurrencyDetailsDTO
import com.example.currex.data.network.models.GoldDTO
import com.example.currex.data.network.models.TopBankExchangeRateDTO
import io.ktor.util.reflect.typeInfo
import javax.inject.Inject
import kotlin.collections.emptyMap

class NetworkSource @Inject constructor(
    private val networkClient: NetworkClient
): NetworkSourceInterface {
    override suspend fun getCurrencyList() : List<CurrencyDTO>{
        try {
            val currencies = networkClient.get<List<CurrencyDTO>>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/currencies?limit=100&offset=0",
                headers = emptyMap(),
                typeInfo = typeInfo<List<CurrencyDTO>>()
            )

            return currencies

        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return emptyList()
    }

    override suspend fun getCurrencyDetail(currency: String ,range: String) : CurrencyDetailsDTO {
        try {
            val currencyDetail = networkClient.get<CurrencyDetailsDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/currencies/${currency}?range=${range}",
                headers = emptyMap(),
                typeInfo = typeInfo<CurrencyDetailsDTO>()
            )

            return currencyDetail

        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return CurrencyDetailsDTO()
    }

    override suspend fun getCurrencyChart(currency: String ,range: String) : CurrencyChartDTO{
        try {
            val chart = networkClient.get<CurrencyChartDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/currencies/${currency}/chart?range=${range}",
                headers = emptyMap(),
                typeInfo = typeInfo<CurrencyDetailsDTO>()
            )

            return chart

        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return CurrencyChartDTO()
    }

    override suspend fun getTopBanks(currencyList: List<String>): TopBankExchangeRateDTO {
        try {

            var currencies = ""
            currencyList.forEachIndexed { index, currency->
                currencies+=currency

                if(currencyList.count()-1 != index)
                currencies+="%2C"
            }


            val topBanks = networkClient.get<TopBankExchangeRateDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/top-banks?currencies=${currencies}",
                headers = emptyMap(),
                typeInfo = typeInfo<TopBankExchangeRateDTO>()
            )

            return topBanks

        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return TopBankExchangeRateDTO()
    }


    override suspend fun getGoldInfo() : List<GoldDTO>{
//        https://currency.nanosoft.uz/api/v1/mobile/gold
        try {
            val gold = networkClient.get<List<GoldDTO>>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/gold",
                headers = emptyMap(),
                typeInfo = typeInfo<List<GoldDTO>>()
            )

            return gold

        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return emptyList()
    }

    override suspend fun getBranches() {
        TODO("Not yet implemented")
    }


    override suspend fun getNearestBranches() {
        TODO("Not yet implemented")
    }

    override suspend fun getBranchesById() {
        TODO("Not yet implemented")
    }

    override suspend fun getAtms() {
        TODO("Not yet implemented")
    }

    override suspend fun getAtmsNearest() {
        TODO("Not yet implemented")
    }

    override suspend fun getAtmsByBankId() {
        TODO("Not yet implemented")
    }
}


