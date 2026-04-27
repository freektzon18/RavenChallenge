package com.example.ravenchallenge.architecture.data.repository

import com.example.ravenchallenge.architecture.data.hackernews.DeletedHit
import com.example.ravenchallenge.architecture.data.hackernews.HackerNewsResponse
import com.example.ravenchallenge.architecture.data.local.room.HitsDao
import com.example.ravenchallenge.architecture.data.net.HackerNewsApiService
import com.example.ravenchallenge.architecture.domain.HackerNewsRepository
import javax.inject.Inject


class HackerNewsRepositoryImpl @Inject constructor(
    private val apiService: HackerNewsApiService,
    private val hitsDao: HitsDao
) : HackerNewsRepository {

    override suspend fun getNewsByPage(page: Int): HackerNewsResponse {
        val dbHits = hitsDao.getAllHits()
        return if (dbHits.isNotEmpty()) {
            HackerNewsResponse(hits = ArrayList(dbHits))
        } else {
            getNewsByPageService(page)
        }
    }

    override suspend fun getNewsByPageService(page: Int): HackerNewsResponse {
        return try {
            val response = apiService.getNews(page = page)
            val deletedIds = hitsDao.getDeletedHitIds().toSet()

            val filteredHits = response.hits.filter { it.objectID !in deletedIds }

            hitsDao.insertHits(filteredHits)
            val dbHits = hitsDao.getAllHits()
            HackerNewsResponse(hits = ArrayList(dbHits), page = response.page)
        }catch (e: Exception){
            val dbHits = hitsDao.getAllHits()
            if (dbHits.isNotEmpty()) {
                HackerNewsResponse(hits = ArrayList(dbHits))
            } else {
                throw e
            }
        }
    }

    override suspend fun deleteHitPermanently(id: String) {
        hitsDao.insertDeletedHit(DeletedHit(id))
        hitsDao.deleteHitFromMainTable(id)
    }
}