package com.example.currex.data.database

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.currex.repository.CurrencyRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class DataSyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val currencyRepository: CurrencyRepository,
    private val scheduler: SyncSchedulerInterface
): CoroutineWorker(
    context,
    workerParams
) {
    override suspend fun doWork(): Result {
        return try {
            currencyRepository.refreshCurrencyListManual()
            Log.d("syncworker","Success")
            scheduler.scheduleNextDailySync()
            Log.d("syncworker","Scheduled next one")

            Result.success()
        } catch (e: Exception){
            Result.retry()
        }
    }


}