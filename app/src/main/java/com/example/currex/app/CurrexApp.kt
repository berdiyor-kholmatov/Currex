package com.example.currex.app

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.example.currex.data.database.SyncSchedulerInterface
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class CurrexApp: Application(), Configuration.Provider {
    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
    @Inject
    lateinit var syncScheduler: SyncSchedulerInterface

    override fun onCreate() {



        super.onCreate()

        syncScheduler.scheduleNextDailySync()
    }
}