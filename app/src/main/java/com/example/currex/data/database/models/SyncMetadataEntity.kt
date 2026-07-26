package com.example.currex.data.database.models

import androidx.room.Entity
import java.time.Instant
import kotlin.time.ExperimentalTime

@Entity(
    tableName = "sync_metadata",
    primaryKeys = ["resourceType", "resourceKey"]
)
data class SyncMetadataEntity @OptIn(ExperimentalTime::class) constructor(
    val resourceType: SyncResourceType,
    val resourceKey: String,
    val lastSuccessfulSyncAt: Instant?,
)
enum class SyncResourceType {

    CURRENCY_LIST,

    CURRENCY_DETAIL

}