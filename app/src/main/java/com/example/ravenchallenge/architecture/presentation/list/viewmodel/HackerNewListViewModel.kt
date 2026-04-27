package com.example.ravenchallenge.architecture.presentation.list.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ravenchallenge.architecture.data.hackernews.Hits
import com.example.ravenchallenge.architecture.data.local.datastore.DataStoreManager
import com.example.ravenchallenge.architecture.domain.DeleteHitUseCase
import com.example.ravenchallenge.architecture.domain.FetchNextPageUseCase
import com.example.ravenchallenge.architecture.domain.GetNewsUseCase
import com.example.ravenchallenge.architecture.domain.RefreshNewsUseCase
import com.example.ravenchallenge.architecture.presentation.state.HackerNewsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HackerNewListViewModel @Inject constructor(
    private val useCase: GetNewsUseCase,
    private val refreshUseCase: RefreshNewsUseCase,
    private val fetchNextUseCase: FetchNextPageUseCase,
    private val deleteHitUseCase: DeleteHitUseCase,
    private val dataStore: DataStoreManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HackerNewsState())
    val uiState = _uiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    private var isFetchingNextPage = false

    fun getNews(){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            when(val result = useCase.invoke()){
                 is GetNewsUseCase.GetNewsResult.Success -> {
                     _uiState.update {
                         it.copy(
                             isLoading = false,
                             items = result.list
                         )
                     }
                 }
                is GetNewsUseCase.GetNewsResult.Error ->{
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.error
                        )
                    }
                }
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.emit(true)
            when (val result = refreshUseCase.invoke()) {
                is RefreshNewsUseCase.RefreshResult.Success -> {
                    _uiState.update { it.copy(items = result.list, isLoading = false) }
                }
                is RefreshNewsUseCase.RefreshResult.Error -> {
                    _uiState.update { it.copy(error = result.error, isLoading = false) }
                }
            }
            _isRefreshing.emit(false)
        }
    }

    fun loadNextPage() {
        if (isFetchingNextPage) return
        viewModelScope.launch {
            isFetchingNextPage = true
            val currentPage = dataStore.lastPage.first()
            val nextPage = currentPage + 1

            when (val result = fetchNextUseCase.invoke(nextPage)) {
                is FetchNextPageUseCase.FetchNextPageResult.Success -> {

                    dataStore.savePage(nextPage)
                    _uiState.update { it.copy(
                        items = result.list)
                    }
                }
                is FetchNextPageUseCase.FetchNextPageResult.Error -> {
                    _uiState.update { it.copy(
                        error = result.error
                    ) }
                }
            }
            isFetchingNextPage = false
        }
    }

    fun deleteHit(hit: Hits) {
        viewModelScope.launch {
            deleteHitUseCase(hit.objectID)

            _uiState.update { currentState ->
                currentState.copy(
                    items = currentState.items.filter { it.objectID != hit.objectID }
                )
            }
        }
    }

}