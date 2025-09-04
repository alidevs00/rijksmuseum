package com.example.ticketswap.data.repository

import arrow.core.Either
import com.example.ticketswap.artObjectDetailApiResponseMock
import com.example.ticketswap.artObjectDetailModelMock
import com.example.ticketswap.collectionApiResponseMock
import com.example.ticketswap.exceptionNetworkErrorMock
import com.example.ticketswap.mockApiResponse
import com.example.ticketswap.objectNumberMock
import com.example.ticketswap.search.data.remote.CollectionApi
import com.example.ticketswap.search.data.repository.CollectionRepositoryImpl
import com.example.ticketswap.search.domain.model.ErrorType
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
import com.example.ticketswap.search.domain.model.ApiError
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.runBlocking
import org.junit.Test

class CollectionRepositoryImplTest {

    private val collectionApi: CollectionApi = mockk()
    private val collectionRepository = CollectionRepositoryImpl(collectionApi)

    @Test
    fun `test getArtObjects returns a list of ArtObjectModel on success`() {
        runBlocking {

            coEvery { collectionApi.getCollection() } returns collectionApiResponseMock

            val result = collectionRepository.getArtObjects()

            assertEquals(
                result,
                Either.Right(mockApiResponse)
            )
        }
    }

    @Test
    fun `test getArtObjects returns NetworkError on failure`() {
        runBlocking {
            coEvery { collectionApi.getCollection() } throws exceptionNetworkErrorMock

            val result = collectionRepository.getArtObjects()

            assertEquals(
                result,
                Either.Left(ApiError(ErrorType.UnknownError, exceptionNetworkErrorMock))
            )
        }
    }

    @Test
    fun `test getArtObjectDetail returns ArtObjectDetailModel on success`() = runBlocking {

        coEvery { collectionApi.getArtObjectDetail(objectNumberMock) } returns artObjectDetailApiResponseMock

        val result = collectionRepository.getArtObjectDetail(objectNumberMock)

        assertEquals(
            result,
            Either.Right(artObjectDetailModelMock)
        )
    }

    @Test
    fun `test getArtObjectDetail returns NetworkError on failure`() = runBlocking {
        coEvery { collectionApi.getArtObjectDetail(objectNumberMock) } throws exceptionNetworkErrorMock

        val result = collectionRepository.getArtObjectDetail(objectNumberMock)

        assertEquals(
            result,
            Either.Left(ApiError(ErrorType.UnknownError, exceptionNetworkErrorMock))
        )
    }

    @Test
    fun `saveLocalArtObjectDetail should add art object detail to the local list`() = runBlocking {

        collectionRepository.saveLocalArtObjectDetail(artObjectDetailModelMock)

        assertEquals(1, collectionRepository.artObjectDetailList.size)
        assertEquals(artObjectDetailModelMock, collectionRepository.artObjectDetailList[0])
    }

    @Test
    fun `getLocalArtObjectDetail should return correct art object detail from the local list`() = runBlocking {
        collectionRepository.saveLocalArtObjectDetail(artObjectDetailModelMock)

        val result = collectionRepository.getLocalArtObjectDetail(objectNumberMock)

        assertEquals(artObjectDetailModelMock, result)
    }

    @Test
    fun `getLocalArtObjectDetail should return default value if art object not found`() = runBlocking {
        val result = collectionRepository.getLocalArtObjectDetail("non-existing")

        assertEquals(ArtObjectDetailModel(), result)
    }

}
