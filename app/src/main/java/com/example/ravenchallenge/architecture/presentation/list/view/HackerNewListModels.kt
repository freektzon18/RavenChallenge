package com.example.ravenchallenge.architecture.presentation.list.view

import com.example.ravenchallenge.architecture.data.hackernews.Hits

data class HackerNewListViewState(
    val hits: List<Hits> = emptyList(),
    val isRefreshing: Boolean = false
)

data class HackerNewListViewActions(
    val onRefresh: () -> Unit,
    val onLoadMore: () -> Unit,
    val onDeleteItem: (Hits) -> Unit,
    val onSelectedItem: () -> Unit
)