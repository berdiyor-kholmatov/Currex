package com.example.currex.data.database

import androidx.room.TypeConverter
import java.time.Instant

class CurrexTypeConverters {
    @TypeConverter
    fun instantToEpochMillis(value: Instant?): Long? {
        return value?.toEpochMilli()
    }

    @TypeConverter
    fun epochMillisToInstant(value: Long?): Instant? {
        return value?.let(Instant::ofEpochMilli)
    }
}
