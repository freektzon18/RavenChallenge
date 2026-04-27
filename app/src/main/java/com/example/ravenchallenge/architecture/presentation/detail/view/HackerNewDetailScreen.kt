package com.example.ravenchallenge.architecture.presentation.detail.view

import androidx.compose.runtime.Composable

@Composable
fun HackerNewDetailScreen(
    onBackAction: () -> Unit
){
    HackerNewDetailView(
        onBack = onBackAction
    )
}