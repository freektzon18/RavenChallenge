package com.example.ravenchallenge.architecture.domain

import com.example.ravenchallenge.architecture.data.hackernews.Hits
import jakarta.inject.Inject

class RefreshNewsUseCase @Inject constructor(
    private val repository: HackerNewsRepository
) {
    suspend operator fun invoke(): RefreshResult {
        return try {
            val response = repository.getNewsByPageService(1)
            RefreshResult.Success(response.hits)
        } catch (e: Exception) {
            RefreshResult.Error(e.message)
        }
    }

    sealed class RefreshResult {
        data class Success(val list: List<Hits>) : RefreshResult()
        data class Error(val error: String?) : RefreshResult()
    }
}