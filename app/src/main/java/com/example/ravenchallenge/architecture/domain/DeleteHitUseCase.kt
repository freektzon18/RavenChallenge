package com.example.ravenchallenge.architecture.domain

import javax.inject.Inject

class DeleteHitUseCase @Inject constructor(
    private val repository: HackerNewsRepository
) {
    suspend operator fun invoke(id: String) {
        repository.deleteHitPermanently(id)
    }
}