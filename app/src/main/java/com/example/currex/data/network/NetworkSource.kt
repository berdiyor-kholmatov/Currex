package com.example.currex.data.network

import android.util.Log
import com.example.currex.data.network.models.BankAtmDTO
import com.example.currex.data.network.models.BankAtmListDTO
import com.example.currex.data.network.models.BankBranchDTO
import com.example.currex.data.network.models.BankBranchListDTO
import com.example.currex.data.network.models.CurrencyChartDTO
import com.example.currex.data.network.models.CurrencyDTO
import com.example.currex.data.network.models.CurrencyDetailsDTO
import com.example.currex.data.network.models.CurrencyListDTO
import com.example.currex.data.network.models.GoldDTO
import com.example.currex.data.network.models.TopBankExchangeRateDTO
import com.example.currex.data.network.models.TopBankExchangeRateListDTO
import io.ktor.util.reflect.typeInfo
import javax.inject.Inject
import kotlin.collections.emptyMap

class NetworkSource @Inject constructor(
    private val networkClient: NetworkClient
): NetworkSourceInterface {
    override suspend fun getCurrencyList() : List<CurrencyDTO>{
        try {
            val currencies = networkClient.get<CurrencyListDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/currencies?limit=100&offset=0",
                headers = emptyMap(),
                typeInfo = typeInfo<CurrencyListDTO>()
            )

            return currencies.items

        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return emptyList()
    }

    override suspend fun getCurrencyDetail(
        currency: String ,range: String
    ) : CurrencyDetailsDTO {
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
                typeInfo = typeInfo<CurrencyChartDTO>()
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


            val topBanks = networkClient.get<TopBankExchangeRateListDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/top-banks?currencies=${currencies}",
                headers = emptyMap(),
                typeInfo = typeInfo<TopBankExchangeRateListDTO>()
            )

            return topBanks.items.firstOrNull()
                ?: TopBankExchangeRateDTO()

        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return TopBankExchangeRateDTO()
    }


    override suspend fun getGoldInfo() : List<GoldDTO>{
//        https://currency.nanosoft.uz/api/v1/mobile/gold
        try {
            // If the API sends a list at root, this is correct.
            // If it sends { "items": [...] }, we would need a GoldListDTO.
            // User says "probably api is sending list", so assuming array at root.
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

    override suspend fun getBranches(
        region: String,
        bank: String,
        limit: Int,
        offset: Int
    ): List<BankBranchDTO> {
        try {
            return networkClient.get<BankBranchListDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/branches" +
                    "?region=$region&bank=$bank&limit=$limit&offset=$offset",
                headers = emptyMap(),
                typeInfo = typeInfo<BankBranchListDTO>()
            ).items
        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return emptyList()
    }


    override suspend fun getNearestBranches(
        latitude: Double,
        longitude: Double,
        limit: Int
    ): List<BankBranchDTO> {
        val url = "https://currency.nanosoft.uz/api/v1/mobile/branches/nearest" +
            "?lat=$latitude&lng=$longitude&limit=$limit"

        val branches = networkClient.get<BankBranchListDTO>(
            url = url,
            headers = emptyMap(),
            typeInfo = typeInfo<BankBranchListDTO>()
        ).items

        Log.d("net", "Nearest branches: ${branches.size} from $url")
        return branches
    }

    override suspend fun getBranchesById(bankId: Int): List<BankBranchDTO> {
        try {
            return networkClient.get<BankBranchListDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/banks/$bankId/branches",
                headers = emptyMap(),
                typeInfo = typeInfo<BankBranchListDTO>()
            ).items
        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return emptyList()
    }

    override suspend fun getAtms(limit: Int, offset: Int): List<BankAtmDTO> {
        try {
            return networkClient.get<BankAtmListDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/atms" +
                    "?limit=$limit&offset=$offset",
                headers = emptyMap(),
                typeInfo = typeInfo<BankAtmListDTO>()
            ).items
        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return emptyList()
    }

    override suspend fun getAtmsNearest(
        latitude: Double,
        longitude: Double,
        limit: Int
    ): List<BankAtmDTO> {
        val url = "https://currency.nanosoft.uz/api/v1/mobile/atms/nearest" +
            "?lat=$latitude&lng=$longitude&limit=$limit"

        val atms = networkClient.get<BankAtmListDTO>(
            url = url,
            headers = emptyMap(),
            typeInfo = typeInfo<BankAtmListDTO>()
        ).items

        Log.d("net", "Nearest ATMs: ${atms.size} from $url")
        return atms
    }

    override suspend fun getAtmsByBankId(bankId: Int): List<BankAtmDTO> {
        try {
            return networkClient.get<BankAtmListDTO>(
                url = "https://currency.nanosoft.uz/api/v1/mobile/banks/$bankId/atms",
                headers = emptyMap(),
                typeInfo = typeInfo<BankAtmListDTO>()
            ).items
        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }
        return emptyList()
    }
}

