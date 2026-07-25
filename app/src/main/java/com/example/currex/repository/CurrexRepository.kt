package com.example.currex.repository

import android.util.Log
import androidx.room.withTransaction
import com.example.currex.data.database.CurrencyDao
import com.example.currex.data.database.CurrexDatabase
import com.example.currex.data.database.mappers.DatabaseMapper
import com.example.currex.data.database.SyncMetadataDao
import com.example.currex.data.database.SyncMetadataEntity
import com.example.currex.data.database.SyncResourceType
import com.example.currex.domain.models.Currency
import com.example.currex.data.network.models.CurrencyDTO
import com.example.currex.data.network.mappers.CurrencyDTOMapper
import com.example.currex.data.network.NetworkClient
import io.ktor.util.reflect.typeInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class CurrexRepository @Inject constructor(
    private val networkClient: NetworkClient,
    private val networkMapper: CurrencyDTOMapper,
    private val currencyDao: CurrencyDao,
    private val syncMetadataDao: SyncMetadataDao,
    private val database: CurrexDatabase,
    private val databaseMapper: DatabaseMapper
): CurrexRepositoryInterface {


    override fun observeCurrencies(): Flow<List<Currency>> = channelFlow{
        launch {
            try {
                refreshCurrenciesIfStale()
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                // Старый кэш продолжит отображаться.
                // Ошибку можно отправить через отдельный Flow.
            }
        }
        currencyDao.observeCurrencies().map { currencies ->
            currencies.map { currency ->
                databaseMapper.modelToDomain(currency)
            }
        }.collect { currencies ->
            send(currencies)
        }
    }

    private suspend fun refreshCurrenciesIfStale() {
        val lastTimeSynced = syncMetadataDao.get(
            type = SyncResourceType.CURRENCY_LIST,
            key = "ALL"
        )
        if (shouldUpdate(lastTimeSynced?.lastSuccessfulSyncAt)) {

            var currencies: List<CurrencyDTO> = emptyList()

            try {
                currencies = networkClient.get<List<CurrencyDTO>>(
                    url = "https://cbu.uz/uz/arkhiv-kursov-valyut/json/",
                    headers = emptyMap(),
                    typeInfo = typeInfo<List<CurrencyDTO>>()
                )
            } catch (e: Exception) {
                Log.e("net", "Error: ${e.message}", e)
            }

            database.withTransaction {
                if (currencies.isNotEmpty()) {
                    currencyDao.deleteNotIn(currencies.map { it.currency })
                } else {
                    currencyDao.deleteAll()
                }
                currencyDao.insert(
                    currencies.map {
                        databaseMapper.domainToModel(
                            networkMapper.modelToDomain(it)
                        )
                    }
                )
                syncMetadataDao.upsert(
                    SyncMetadataEntity(
                        resourceType = SyncResourceType.CURRENCY_LIST,
                        resourceKey = "ALL",
                        lastSuccessfulSyncAt = Instant.now(Clock.systemUTC())
                    )
                )
            }


        }



//        if(lastTimeSynced.lastSuccessfulSyncAt. >= )

    }


    suspend fun getCurrencies(): List<Currency> {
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


fun shouldUpdate(
    lastSuccessfulUpdate: Instant?,
    clock: Clock = Clock.systemUTC()
): Boolean {
    val now = Instant.now(clock)
    val requiredCheckpoint = latestRequiredCheckpoint(now)

    return lastSuccessfulUpdate == null ||
            lastSuccessfulUpdate.isBefore(requiredCheckpoint)
}

fun latestRequiredCheckpoint(now: Instant): Instant {
    val utcDate = now.atZone(ZoneOffset.UTC).toLocalDate()

    val todayAt10 = utcDate
        .atTime(10, 0)
        .toInstant(ZoneOffset.UTC)

    val todayAt14 = utcDate
        .atTime(14, 0)
        .toInstant(ZoneOffset.UTC)

    return when {
        !now.isBefore(todayAt14) -> todayAt14
        !now.isBefore(todayAt10) -> todayAt10

        else -> utcDate
            .minusDays(1)
            .atTime(14, 0)
            .toInstant(ZoneOffset.UTC)
    }
}