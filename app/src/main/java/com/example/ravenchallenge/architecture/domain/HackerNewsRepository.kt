package com.example.ravenchallenge.architecture.domain

import com.example.ravenchallenge.architecture.data.hackernews.HackerNewsResponse

interface HackerNewsRepository {

    suspend fun getNewsByPage(page: Int): HackerNewsResponse
    suspend fun getNewsByPageService(page: Int): HackerNewsResponse

    suspend fun deleteHitPermanently(id: String)

}