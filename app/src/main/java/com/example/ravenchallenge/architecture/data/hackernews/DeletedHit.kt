package com.example.ravenchallenge.architecture.data.hackernews

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deleted_hits")
data class DeletedHit(
    @PrimaryKey val objectID: String
)
