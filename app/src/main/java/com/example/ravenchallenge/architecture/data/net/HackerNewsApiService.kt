package com.example.ravenchallenge.architecture.data.net

import com.example.ravenchallenge.architecture.data.hackernews.HackerNewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface HackerNewsApiService {
    @GET("api/v1/search_by_date?query=android")
    suspend fun getNews(@Query("page") page: Int): HackerNewsResponse
}