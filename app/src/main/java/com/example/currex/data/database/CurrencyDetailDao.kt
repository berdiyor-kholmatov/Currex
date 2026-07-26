package com.example.currex.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.currex.data.database.models.CurrencyDetailsEntity
import com.example.currex.data.database.models.CurrencyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CurrencyDetailDao{
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(currency : CurrencyDetailsEntity)

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun update(currency : CurrencyDetailsEntity)

    @Query("DELETE FROM currencyDetail")
    suspend fun deleteAll()

    @Query("DELETE FROM currencyDetail WHERE currencyId = :currencyId")
    suspend fun deleteByCurrencyId(currencyId: String)

    @Query("SELECT * FROM currencyDetail WHERE currencyId = :currencyId")
    fun observeById(currencyId: String) : Flow<CurrencyDetailsEntity>

}