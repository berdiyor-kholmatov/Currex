package com.example.currex.repository

import android.util.Log
import androidx.room.withTransaction
import com.example.currex.data.database.CurrencyDao
import com.example.currex.data.database.CurrencyDetailDao
import com.example.currex.data.database.CurrexDatabase
import com.example.currex.data.database.SyncMetadataDao
import com.example.currex.data.database.models.SyncMetadataEntity
import com.example.currex.data.database.models.SyncResourceType
import com.example.currex.data.database.mappers.CurrencyDatabaseMapper
import com.example.currex.data.database.mappers.CurrencyDetailsDatabaseMapper
import com.example.currex.data.network.NetworkSource
import com.example.currex.data.network.mappers.CurrencyChartDTOMapper
import com.example.currex.data.network.mappers.CurrencyDTOMapper
import com.example.currex.data.network.mappers.CurrencyDetailsDTOMapper
import com.example.currex.data.network.models.CurrencyDTO
import com.example.currex.data.network.models.CurrencyDetailsDTO
import com.example.currex.domain.models.Currency
import com.example.currex.domain.models.CurrencyChart
import com.example.currex.domain.models.CurrencyDetails
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class CurrencyRepository @Inject constructor(
    private val currencyNetworkMapper: CurrencyDTOMapper,
    private val currencyChartNetworkMapper: CurrencyChartDTOMapper,
    private val networkSource: NetworkSource,
    private val currencyDao: CurrencyDao,
    private val currencyDetailDao: CurrencyDetailDao,
    private val syncMetadataDao: SyncMetadataDao,
    private val database: CurrexDatabase,
    private val currencyListMapper: CurrencyDatabaseMapper,
    private val currencyDetailDatabaseMapper: CurrencyDetailsDatabaseMapper,
    private val currencyDetailNetworkMapper: CurrencyDetailsDTOMapper
) : CurrencyRepositoryInterface {

    override fun observeCurrencies(): Flow<List<Currency>> = channelFlow {
        launch {
            refreshCurrenciesIfStale(
                key = "ALL", type = SyncResourceType.CURRENCY_LIST
            )
        }
        currencyDao.observeCurrencies().map { currencies ->
            currencies.map { currency ->
                currencyListMapper.modelToDomain(currency)
            }
        }.collect { currencies ->
            send(currencies)
        }
    }

    override fun observeLastSyncTime(): Flow<Instant?> {
        return syncMetadataDao.observe(SyncResourceType.CURRENCY_LIST, "ALL")
            .map { it?.lastSuccessfulSyncAt }
    }

    override fun observeCurrencyDetail(
        currency: String,
        range: String
    ): Flow<CurrencyDetails> = channelFlow {
        launch {
            refreshCurrenciesIfStale(
                key = currency, type = SyncResourceType.CURRENCY_DETAIL
            )
        }
        currencyDetailDao.observeById(currency).map { detail ->
            currencyDetailDatabaseMapper.modelToDomain(detail)
        }.collect { detail ->
            send(detail)
        }
    }

    override suspend fun getCurrencyChart(
        currency: String,
        range: String
    ): CurrencyChart {
        return currencyChartNetworkMapper.modelToDomain(networkSource.getCurrencyChart(currency, range))
    }

    private suspend fun refreshCurrenciesIfStale(key: String, type: SyncResourceType) {
        try {
            val lastTimeSynced = syncMetadataDao.get(
                type = type,
                key = key
            )
            val cacheIsEmpty = type == SyncResourceType.CURRENCY_LIST &&
                    currencyDao.countCurrencies() == 0
            val detailBanksCacheIsEmpty = type == SyncResourceType.CURRENCY_DETAIL &&
                    currencyDetailDao.countBanksByCurrencyId(key) == 0

            if (cacheIsEmpty || detailBanksCacheIsEmpty || shouldUpdate(lastTimeSynced?.lastSuccessfulSyncAt)) {
                Log.d("update", "updated $key")
                when (type) {
                    SyncResourceType.CURRENCY_LIST -> {
                        syncCurrencyList()
                    }

                    SyncResourceType.CURRENCY_DETAIL -> {
                        syncCurrencyDetail(key)
                    }

                    else -> {
                        TODO("not implemented yet")
                    }
                }
            }
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            Log.e("refresh", "Error refreshing $key: ${exception.message}", exception)
        }
    }

    private suspend fun syncCurrencyList() {
        var currencies: List<CurrencyDTO> = emptyList()

        try {
            currencies = networkSource.getCurrencyList()
            Log.d("network", "syncCurrencyList: $currencies")
        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }

        database.withTransaction {
            if (currencies.isEmpty()) {
                return@withTransaction
            }

            currencyDao.deleteNotIn(currencies.map { it.currency })
            currencyDao.insert(
                currencies.map {
                    currencyListMapper.domainToModel(
                        currencyNetworkMapper.modelToDomain(it)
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

    private suspend fun syncCurrencyDetail(key: String) {
        var currency = CurrencyDetailsDTO()

        try {
            currency = networkSource.getCurrencyDetail(key)
        } catch (e: Exception) {
            Log.e("net", "Error: ${e.message}", e)
        }

        database.withTransaction {
            val detail = currencyDetailDatabaseMapper.domainToModel(
                currencyDetailNetworkMapper.modelToDomain(currency)
            )
            val currencyId = detail.currency.currencyId

            currencyDetailDao.insertCurrency(detail.currency)
            currencyDetailDao.deleteBanksByCurrencyId(currencyId)
            currencyDetailDao.insertBanks(
                detail.banks.map { bank ->
                    bank.copy(currencyId = currencyId)
                }
            )
            syncMetadataDao.upsert(
                SyncMetadataEntity(
                    resourceType = SyncResourceType.CURRENCY_DETAIL,
                    resourceKey = key,
                    lastSuccessfulSyncAt = Instant.now(Clock.systemUTC())
                )
            )
        }
    }

    override suspend fun refreshCurrencyList() {
        refreshCurrenciesIfStale(
            key = "ALL", type = SyncResourceType.CURRENCY_LIST
        )
    }

    override suspend fun refreshCurrencyListManual() {
        syncCurrencyList()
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
        .atTime(5, 0)
        .toInstant(ZoneOffset.UTC)

    val todayAt14 = utcDate
        .atTime(9, 0)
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
