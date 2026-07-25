package com.example.currex.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.currex.data.database.models.CurrencyEntity

@Database(entities = [CurrencyEntity::class], version = 1, exportSchema = false)
abstract class CurrexDatabase: RoomDatabase() {
    abstract fun getCurrencyDao(): CurrencyDao
    abstract fun getSyncMetadataDao(): SyncMetadataDao
}