package com.example.currex.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.currex.data.database.models.CurrencyDetailsEntity
import com.example.currex.data.database.models.CurrencyEntity
import com.example.currex.data.database.models.SyncMetadataEntity

@Database(entities = [CurrencyEntity::class, CurrencyDetailsEntity::class, SyncMetadataEntity::class], version = 1, exportSchema = false)
abstract class CurrexDatabase: RoomDatabase() {
    abstract fun getCurrencyDao(): CurrencyDao
    abstract fun getCurrencyDetailDao(): CurrencyDetailDao
    abstract fun getSyncMetadataDao(): SyncMetadataDao


}