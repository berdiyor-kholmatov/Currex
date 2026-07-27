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
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ) : CurrexDatabase {
        return Room.databaseBuilder(context, CurrexDatabase::class.java, "videos.db")
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }

    @Provides
//    @Singleton
    fun provideCurrencyDao(database: CurrexDatabase): CurrencyDao = database.getCurrencyDao()
    @Provides
//    @Singleton
    fun provideCurrencyDetailDao(database: CurrexDatabase): CurrencyDetailDao = database.getCurrencyDetailDao()
    @Provides
//    @Singleton
    fun provideSyncMetadata(database: CurrexDatabase): SyncMetadataDao = database.getSyncMetadataDao()

}
