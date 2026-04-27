package com.example.ravenchallenge.architecture.presentation.state

import com.example.ravenchallenge.architecture.data.hackernews.Hits

data class HackerNewsState(
    val isLoading: Boolean = false,
    val items: List<Hits> = emptyList(),
    val error: String? = null
)
