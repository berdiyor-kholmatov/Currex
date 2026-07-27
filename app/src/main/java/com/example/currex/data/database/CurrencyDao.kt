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

    @Query("SELECT * FROM currencies")
    fun observeCurrencies() : Flow<List<CurrencyEntity>>

    @Query("SELECT COUNT(*) FROM currencies WHERE currencyId != ''")
    suspend fun countCurrencies(): Int

}
