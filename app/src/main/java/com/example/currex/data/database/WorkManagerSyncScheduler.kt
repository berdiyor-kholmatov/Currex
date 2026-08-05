package com.example.currex.data.database

import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import javax.inject.Inject
import java.time.Duration
import java.time.Instant
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.util.concurrent.TimeUnit

class WorkManagerSyncScheduler @Inject constructor(
    private val workManager: WorkManager
) : SyncSchedulerInterface {
    override fun scheduleNextDailySync() {
        val request = OneTimeWorkRequestBuilder<DataSyncWorker>()
            .setInitialDelay(calculateDelayUntil5AmUtc(), TimeUnit.MILLISECONDS)
            .build()

        workManager.enqueue(request)
    }

    private fun calculateDelayUntil5AmUtc(): Long {
        val now = Instant.now()

        var nextRun = ZonedDateTime.now(ZoneOffset.UTC)
            .withHour(14)
            .withMinute(50)
            .withSecond(0)
            .withNano(0)

        if (nextRun.toInstant().isBefore(now) || nextRun.toInstant() == now) {
            nextRun = nextRun.plusDays(1)
        }

        return Duration.between(now, nextRun.toInstant()).toMillis()
    }

}