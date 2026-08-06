package com.example.currex.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.currex.data.database.models.CurrencyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CurrencyDao{
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(currencies : List<CurrencyEntity>)

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun update(currencies : List<CurrencyEntity>)

    @Query("DELETE FROM currencies")
    suspend fun deleteAll()

    @Query("DELETE FROM currencies WHERE currencyId NOT IN (:currencyIds)")
    suspend fun deleteNotIn(currencyIds: List<String>)

    @Query("""
        SELECT * FROM currencies
        ORDER BY
            CASE
                WHEN UPPER(currencyId) = 'USD' THEN 1
                WHEN UPPER(currencyId) = 'EUR' THEN 2
                WHEN UPPER(currencyId) = 'RUB' THEN 3
                WHEN (SELECT 1 FROM bank_exchange_offers WHERE bank_exchange_offers.currencyId = currencies.currencyId LIMIT 1) IS NOT NULL THEN 4
                ELSE 5
            END,
            currencyId ASC
    """)
    fun observeCurrencies() : Flow<List<CurrencyEntity>>

    @Query("SELECT COUNT(*) FROM currencies WHERE currencyId != ''")
    suspend fun countCurrencies(): Int

}
