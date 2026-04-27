package com.example.ravenchallenge.architecture.data.hackernews

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "hits")
data class Hits(
    @PrimaryKey
    @SerializedName("objectID")
    var objectID: String = "",
    @SerializedName("_tags")
    var tags: ArrayList<String> = arrayListOf(),
    @SerializedName("author")
    var author: String = "",
    @SerializedName("children")
    var children: ArrayList<Int> = arrayListOf(),
    @SerializedName("created_at")
    var createdAt: String = "",
    @SerializedName("story_title")
    var storyTitle: String = "",
    @SerializedName("title")
    var title: String = "",
    @SerializedName("story_url")
    var storyUrl: String = "",
    @SerializedName("url")
    var sUrl: String = ""
)
