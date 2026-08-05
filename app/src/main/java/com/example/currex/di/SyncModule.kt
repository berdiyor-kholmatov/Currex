package com.example.currex.di

import android.content.Context
import androidx.work.WorkManager
import com.example.currex.data.database.SyncSchedulerInterface
import com.example.currex.data.database.WorkManagerSyncScheduler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class SyncModule {

    @Provides
    @Singleton
    fun provideSyncScheduler(
        impl: WorkManagerSyncScheduler
    ): SyncSchedulerInterface {
        return impl
    }

    @Provides
    @Singleton
    fun provideWorkManager(
        @ApplicationContext context: Context
    ): WorkManager {
        return WorkManager.getInstance(context)
    }
}
