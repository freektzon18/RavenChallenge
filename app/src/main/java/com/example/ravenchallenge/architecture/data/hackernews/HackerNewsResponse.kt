package com.example.ravenchallenge.architecture.data.hackernews

import com.google.gson.annotations.SerializedName

data class HackerNewsResponse(
    @SerializedName("hits") var hits: ArrayList<Hits> = arrayListOf(),
    @SerializedName("page") var page: Int? = null
)