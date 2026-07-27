package com.example.currex.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.currex.data.database.models.BankExchangeOfferEntity
import com.example.currex.data.database.models.CurrencyEntity
import com.example.currex.data.database.models.SyncMetadataEntity

@Database(
    entities = [
        CurrencyEntity::class,
        BankExchangeOfferEntity::class,
        SyncMetadataEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(CurrexTypeConverters::class)
abstract class CurrexDatabase: RoomDatabase() {
    abstract fun getCurrencyDao(): CurrencyDao
    abstract fun getCurrencyDetailDao(): CurrencyDetailDao
    abstract fun getSyncMetadataDao(): SyncMetadataDao


}
