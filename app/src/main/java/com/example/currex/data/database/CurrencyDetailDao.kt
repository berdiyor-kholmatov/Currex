package com.example.currex.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.currex.data.database.models.BankExchangeOfferEntity
import com.example.currex.data.database.models.CurrencyDetailsRelation
import com.example.currex.data.database.models.CurrencyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CurrencyDetailDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCurrency(currency: CurrencyEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBanks(banks: List<BankExchangeOfferEntity>)

    @Query("DELETE FROM bank_exchange_offers")
    suspend fun deleteAllBanks()

    @Query("DELETE FROM bank_exchange_offers WHERE currencyId = :currencyId")
    suspend fun deleteBanksByCurrencyId(currencyId: String)

    @Query("SELECT COUNT(*) FROM bank_exchange_offers WHERE currencyId = :currencyId")
    suspend fun countBanksByCurrencyId(currencyId: String): Int

    @Transaction
    @Query("SELECT * FROM currencies WHERE currencyId = :currencyId")
    fun observeById(currencyId: String): Flow<CurrencyDetailsRelation>
}
