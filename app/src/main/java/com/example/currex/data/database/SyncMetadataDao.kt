package com.example.currex.data.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.currex.data.database.models.SyncMetadataEntity
import com.example.currex.data.database.models.SyncResourceType


import kotlinx.coroutines.flow.Flow

@Dao
interface SyncMetadataDao {

    @Upsert
    suspend fun upsert(metadata: SyncMetadataEntity)

    @Query(
        """
        SELECT * FROM sync_metadata
        WHERE resourceType = :type
        AND resourceKey = :key
        LIMIT 1
        """
    )
    suspend fun get(
        type: SyncResourceType,
        key: String
    ): SyncMetadataEntity?

    @Query(
        """
        SELECT * FROM sync_metadata
        WHERE resourceType = :type
        AND resourceKey = :key
        LIMIT 1
        """
    )
    fun observe(
        type: SyncResourceType,
        key: String
    ): Flow<SyncMetadataEntity?>
}
