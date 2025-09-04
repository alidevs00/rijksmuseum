package com.example.ticketswap.presentation.screens.detail_screen

import arrow.core.Either
import com.example.ticketswap.artObjectDetailModelMock
import com.example.ticketswap.networkErrorMessageMock
import com.example.ticketswap.search.domain.model.ApiError
import com.example.ticketswap.search.domain.model.ErrorType
import com.example.ticketswap.search.domain.repository.CollectionRepository
import com.example.ticketswap.search.presentation.screens.detail_screen.DetailScreenViewModel
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.just
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@ExperimentalCoroutinesApi
@RunWith(JUnit4::class)
class DetailScreenViewModelTest {

    private lateinit var viewModel: DetailScreenViewModel
    private lateinit var mockRepository: CollectionRepository

    private val testDispatcher = StandardTestDispatcher()
    private val testScope = TestScope(testDispatcher)

    @Before
    fun setup() {
        mockRepository = mockk()
        viewModel = DetailScreenViewModel(mockRepository)

        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when getArtObjectDetails is called successfully, state is updated with artObject`() =
        testScope.runTest {
            coEvery { mockRepository.getArtObjectDetail(any()) } returns Either.Right(
                artObjectDetailModelMock
            )
            coEvery { mockRepository.saveLocalArtObjectDetail(any()) } just Runs

            viewModel.getArtObjectDetails("1")

            val state = viewModel.state.value
            assertEquals(artObjectDetailModelMock, state.artObject)
            assertTrue(state.isLoading)
            assertNull(state.errorMessage)
        }

    @Test
    fun `when getArtObjectDetails is called with failure, state is updated with error message`() =
        testScope.runTest {
            coEvery { mockRepository.getArtObjectDetail(any()) } returns Either.Left(
                ApiError(
                    ErrorType.NetworkError,
                    Exception(networkErrorMessageMock)
                )
            )
            coEvery { mockRepository.getLocalArtObjectDetail(any()) } returns artObjectDetailModelMock

            viewModel.getArtObjectDetails("1")

            advanceUntilIdle() //waits for asynchronous jobs finishes

            val state = viewModel.state.value
            assertEquals(networkErrorMessageMock, state.errorMessage)
            assertFalse(state.isLoading)
        }

    @Test
    fun `when getArtObjectDetails is called, it should set loading to true initially`() =
        testScope.runTest {
            coEvery { mockRepository.getArtObjectDetail(any()) } returns Either.Left(
                ApiError(
                    ErrorType.NetworkError,
                    Exception(networkErrorMessageMock)
                )
            )
            coEvery { mockRepository.getLocalArtObjectDetail(any()) } returns artObjectDetailModelMock

            viewModel.getArtObjectDetails("1")

            val state = viewModel.state.value
            assertTrue(state.isLoading)
        }
}

