package com.example.ravenchallenge.architecture.domain

import com.example.ravenchallenge.architecture.data.hackernews.Hits
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(
    private val repository: HackerNewsRepository
) {
    suspend operator fun invoke(): GetNewsResult  {
        return try {
            val response = repository.getNewsByPage(1)
            GetNewsResult.Success(response.hits)
        }catch (e: Exception){
            GetNewsResult.Error(e.message)
        }
    }

    sealed class GetNewsResult{
        data class Success(val list: List<Hits>): GetNewsResult()
        data class Error(val error: String?): GetNewsResult()
    }
}