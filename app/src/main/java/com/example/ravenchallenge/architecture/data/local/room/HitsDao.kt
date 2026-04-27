package com.example.ravenchallenge.architecture.data.local.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ravenchallenge.architecture.data.hackernews.DeletedHit
import com.example.ravenchallenge.architecture.data.hackernews.Hits

@Dao
interface HitsDao {
    @Query("SELECT * FROM hits ORDER BY createdAt DESC")
    suspend fun getAllHits(): List<Hits>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHits(hits: List<Hits>): LongArray

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeletedHit(deletedHit: DeletedHit): Long

    @Query("SELECT objectID FROM deleted_hits")
    suspend fun getDeletedHitIds(): List<String>

    @Query("DELETE FROM hits WHERE objectID = :id")
    suspend fun deleteHitFromMainTable(id: String): Int
}