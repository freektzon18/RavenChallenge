package com.example.ravenchallenge.architecture.presentation.list.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ravenchallenge.R
import com.example.ravenchallenge.architecture.data.hackernews.Hits
import com.example.ravenchallenge.architecture.presentation.components.DeleteConfirmationDialog
import com.example.ravenchallenge.architecture.presentation.components.RavenNeonLoader
import com.example.ravenchallenge.architecture.presentation.components.RavenTopAppBar
import com.example.ravenchallenge.architecture.presentation.components.ViewConnectionError
import com.example.ravenchallenge.architecture.presentation.list.viewmodel.HackerNewListViewModel

@Composable
fun NewListScreen(
    modifier: Modifier,
    onItemSelected: () -> Unit
) {
    val viewModel: HackerNewListViewModel = hiltViewModel()
    val state by viewModel.uiState.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }
    var itemToDelete by remember { mutableStateOf<Hits?>(null) }

    if (showDeleteDialog && itemToDelete != null) {
        DeleteConfirmationDialog(
            onConfirm = {
                viewModel.deleteHit(itemToDelete!!)
                showDeleteDialog = false
                itemToDelete = null
            },
            onDismiss = {
                showDeleteDialog = false
                itemToDelete = null
                viewModel.getNews()
            }
        )
    }

    LaunchedEffect(Unit) {
        viewModel.getNews()
    }

    Scaffold(
        topBar = {
            RavenTopAppBar(
                title = stringResource(R.string.hacker_new_title_list_news),
                onNavClick = {

                })
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            if (state.isLoading && state.items.isEmpty()) {
                RavenNeonLoader()
            } else {
                if (state.items.isNotEmpty()) {
                    HackerNewListView(
                        modifier = modifier.fillMaxSize(),
                        states = HackerNewListViewState(
                            hits = state.items,
                            isRefreshing = isRefreshing
                        ),
                        actions = HackerNewListViewActions(
                            onRefresh = { viewModel.refresh() },
                            onLoadMore = { viewModel.loadNextPage() },
                            onDeleteItem = { hit ->
                                itemToDelete = hit
                                showDeleteDialog = true
                            },
                            onSelectedItem = { onItemSelected.invoke() }
                        )
                    )
                } else if (!state.isLoading) {
                    ViewConnectionError(viewModel)
                }
            }
        }
    }
}