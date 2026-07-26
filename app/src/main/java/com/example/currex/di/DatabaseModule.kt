package com.example.currex.di

import android.content.Context
import androidx.room.Room
import com.example.currex.data.database.CurrencyDao
import com.example.currex.data.database.CurrencyDetailDao
import com.example.currex.data.database.CurrexDatabase
import com.example.currex.data.database.SyncMetadataDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ) : CurrexDatabase {
        return Room.databaseBuilder(context, CurrexDatabase::class.java, "videos.db")
            .fallbackToDestructiveMigration(dropAllTables = true)
            .allowMainThreadQueries()
            .build()
    }

    @Provides
    fun provideCurrencyDao(database: CurrexDatabase): CurrencyDao = database.getCurrencyDao()
    @Provides
    fun provideCurrencyDetailDao(database: CurrexDatabase): CurrencyDetailDao = database.getCurrencyDetailDao()
    @Provides
    fun provideSyncMetadata(database: CurrexDatabase): SyncMetadataDao = database.getSyncMetadataDao()

}