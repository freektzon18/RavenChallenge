package com.example.ravenchallenge.architecture.data.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.ravenchallenge.architecture.data.hackernews.DeletedHit
import com.example.ravenchallenge.architecture.data.hackernews.Hits

@Database(
    entities = [Hits::class, DeletedHit::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun hitsDao(): HitsDao
}