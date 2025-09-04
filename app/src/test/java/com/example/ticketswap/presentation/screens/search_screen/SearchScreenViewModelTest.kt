package com.example.ticketswap.presentation.screens.search_screen

import arrow.core.Either
import com.example.ticketswap.artObjectsListMock
import com.example.ticketswap.networkErrorMessageMock
import com.example.ticketswap.search.domain.model.ApiError
import com.example.ticketswap.search.domain.model.ErrorType
import com.example.ticketswap.search.domain.repository.CollectionRepository
import com.example.ticketswap.search.presentation.screens.search_screen.SearchScreenViewModel
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import org.junit.Before
import org.junit.After
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@ExperimentalCoroutinesApi
@RunWith(JUnit4::class)
class SearchScreenViewModelTest {

    private lateinit var viewModel: SearchScreenViewModel
    private lateinit var mockRepository: CollectionRepository

    private val testDispatcher = StandardTestDispatcher() // Dispatcher para pruebas
    private val testScope = TestScope(testDispatcher)

    @Before
    fun setup() {
        mockRepository = mockk()
        viewModel = SearchScreenViewModel(mockRepository)

        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when getArtObjects returns success, state is updated with artObjects`() =
        testScope.runTest {
            coEvery { mockRepository.getArtObjects() } returns Either.Right(artObjectsListMock)

            viewModel.getArtObjects()

            advanceUntilIdle()

            val state = viewModel.state.first()
            assertEquals(artObjectsListMock, state.artObjects)
            assertFalse(state.isLoading)
            assertNull(state.errorMessage)
        }

    @Test
    fun `when getArtObjects returns failure, state is updated with error message`() =
        testScope.runTest {
            coEvery { mockRepository.getArtObjects() } returns Either.Left(
                ApiError(
                    ErrorType.NetworkError,
                    Exception(networkErrorMessageMock)
                )
            )

            viewModel.getArtObjects()

            advanceUntilIdle()

            val state = viewModel.state.first()
            assertFalse(state.isLoading)
            assertEquals(networkErrorMessageMock, state.errorMessage)
        }

    @Test
    fun `when getArtObjects is called, loading is true initially`() =
        testScope.runTest {
            coEvery { mockRepository.getArtObjects() } returns Either.Right(artObjectsListMock)

            viewModel.getArtObjects()

            val state = viewModel.state.first()
            assertTrue(state.isLoading)
        }
}

