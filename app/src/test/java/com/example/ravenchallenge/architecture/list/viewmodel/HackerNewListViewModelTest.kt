package com.example.ravenchallenge.architecture.list.viewmodel


import app.cash.turbine.test
import com.example.ravenchallenge.architecture.data.hackernews.Hits
import com.example.ravenchallenge.architecture.data.local.datastore.DataStoreManager
import com.example.ravenchallenge.architecture.domain.DeleteHitUseCase
import com.example.ravenchallenge.architecture.domain.FetchNextPageUseCase
import com.example.ravenchallenge.architecture.domain.GetNewsUseCase
import com.example.ravenchallenge.architecture.domain.RefreshNewsUseCase
import com.example.ravenchallenge.architecture.presentation.list.viewmodel.HackerNewListViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HackerNewListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private val getNewsUseCase: GetNewsUseCase = mockk()
    private val refreshNewsUseCase: RefreshNewsUseCase = mockk()
    private val fetchNextUseCase: FetchNextPageUseCase = mockk()
    private val deleteHitUseCase: DeleteHitUseCase = mockk()
    private val dataStore: DataStoreManager = mockk(relaxed = true)

    private lateinit var viewModel: HackerNewListViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = HackerNewListViewModel(
            getNewsUseCase,
            refreshNewsUseCase,
            fetchNextUseCase,
            deleteHitUseCase,
            dataStore
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `GIVEN success result WHEN getNews is called THEN update uiState with items`() = runTest {
        // Arrange: Preparamos la mentira
        val mockHits = listOf(Hits(objectID = "123", storyTitle = "Raven is Awesome"))
        coEvery { getNewsUseCase.invoke() } returns GetNewsUseCase.GetNewsResult.Success(mockHits)

        viewModel.getNews()
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            Assert.assertEquals(mockHits, state.items)
            Assert.assertEquals(false, state.isLoading)
        }
    }

    @Test
    fun `GIVEN error result WHEN getNews is called THEN update uiState with error message`() = runTest {
        val errorMessage = "No internet, bro"
        coEvery { getNewsUseCase.invoke() } returns GetNewsUseCase.GetNewsResult.Error(errorMessage)

        viewModel.getNews()
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            Assert.assertEquals(errorMessage, state.error)
            Assert.assertEquals(false, state.isLoading)
        }
    }

    @Test
    fun `WHEN deleteHit is called THEN items list should be filtered immediately`() = runTest {
        val hit1 = Hits(objectID = "1", storyTitle = "Keep")
        val hit2 = Hits(objectID = "2", storyTitle = "Delete")
        coEvery { getNewsUseCase.invoke() } returns GetNewsUseCase.GetNewsResult.Success(listOf(hit1, hit2))
        coEvery { deleteHitUseCase.invoke(any()) } returns Unit

        viewModel.getNews()
        advanceUntilIdle()

        viewModel.deleteHit(hit2)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            Assert.assertEquals(1, state.items.size)
            Assert.assertEquals("1", state.items[0].objectID)
        }
        coVerify { deleteHitUseCase.invoke("2") }
    }
}