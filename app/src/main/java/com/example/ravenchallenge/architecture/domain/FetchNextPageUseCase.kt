package com.example.ravenchallenge.architecture.domain

import com.example.ravenchallenge.architecture.data.hackernews.Hits
import jakarta.inject.Inject

class FetchNextPageUseCase @Inject constructor(
    private val repository: HackerNewsRepository
) {
    suspend operator fun invoke(page: Int): FetchNextPageResult {
        return try {
            val response = repository.getNewsByPageService(page)
            FetchNextPageResult.Success(response.hits)
        } catch (e: Exception) {
            FetchNextPageResult.Error(e.message)
        }
    }

    sealed class FetchNextPageResult {
        data class Success(val list: List<Hits>) : FetchNextPageResult()
        data class Error(val error: String?) : FetchNextPageResult()
    }
}