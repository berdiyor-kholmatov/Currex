package com.example.currex.repository

import android.util.Log
import com.example.currex.domain.Currency
import com.example.currex.network.CurrencyDTO
import com.example.currex.network.CurrencyDTOMapper
import com.example.currex.network.NetworkClient
import io.ktor.util.reflect.typeInfo
import javax.inject.Inject

class CurrexRepository @Inject constructor(
    private val networkClient: NetworkClient,
    private val networkMapper: CurrencyDTOMapper
): CurrexRepositoryInterface {

    override suspend fun getCurrencies(): List<Currency> {
        try {
            val currencies = networkClient.get<List<CurrencyDTO>>(
                url = "https://cbu.uz/uz/arkhiv-kursov-valyut/json/",
                headers = emptyMap(),
                typeInfo = typeInfo<List<CurrencyDTO>>()
            )
            return currencies.map { currency ->
                networkMapper.modelToDomain(currency)
            }
        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
            return emptyList()
        }
    }
}