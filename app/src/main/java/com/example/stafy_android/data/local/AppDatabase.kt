package com.example.stafy_android.data.local

import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.RoomDatabase

@Entity(tableName = "cached_responses")
data class CachedResponse(
    @PrimaryKey val endpoint: String,
    val data: String,
    val timestamp: Long
)

@Database(entities = [CachedResponse::class], version = 1)
abstract class AppDatabase : RoomDatabase()
