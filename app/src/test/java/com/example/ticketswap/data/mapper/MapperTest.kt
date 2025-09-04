package com.example.ticketswap.data.mapper

import com.example.ticketswap.apiResponseMock
import com.example.ticketswap.artObjectEntityListMock
import com.example.ticketswap.exceptionHTTP400Mock
import com.example.ticketswap.exceptionHTTP404Mock
import com.example.ticketswap.exceptionHTTP500Mock
import com.example.ticketswap.exceptionIOMock
import com.example.ticketswap.exceptionUnknownErrorMock
import com.example.ticketswap.search.data.entity.CollectionApiResponse
import com.example.ticketswap.search.data.mapper.toModel
import com.example.ticketswap.search.data.mapper.toNetworkError
import com.example.ticketswap.search.domain.model.ErrorType
import junit.framework.TestCase.assertEquals
import org.junit.Test

class MapperTest {

    @Test
    fun `toModel maps CollectionApiResponse to List of ArtObjectModel`() {
        val apiResponse = CollectionApiResponse(artObjects = artObjectEntityListMock)

        val result = apiResponse.toModel()

        assertEquals(2, result.size)
        assertEquals("1", result[0].objectNumber)
        assertEquals("Art Piece 1", result[0].title)
        assertEquals("2", result[1].objectNumber)
        assertEquals("Art Piece 2", result[1].title)
    }

    @Test
    fun `toModel maps ArtObjectDetailApiResponse to ArtObjectDetailModel`() {
        val result = apiResponseMock.toModel()

        assertEquals("1", result.objectNumber)
        assertEquals("https://image.url", result.webImage)
        assertEquals(listOf("Painting", "Portrait"), result.objectCollection)
        assertEquals("#FFFFFF", result.color)
        assertEquals("Title", result.label.title)
        assertEquals("Maker", result.label.makerLine)
        assertEquals("Description", result.label.description)
        assertEquals(true, result.hasImage)
    }

    @Test
    fun `toServerError maps HttpException to ServerError with code 500`() {
        val result = exceptionHTTP500Mock.toNetworkError()

        assertEquals(ErrorType.ServerError, result.error)
        assertEquals(exceptionHTTP500Mock, result.t)
    }

    @Test
    fun `toServerError maps HttpException to ServerError`() {
        val result = exceptionHTTP400Mock.toNetworkError()

        assertEquals(ErrorType.UnknownError, result.error)
        assertEquals(exceptionHTTP400Mock, result.t)
    }

    @Test
    fun `toNetworkError should return ServerError when HttpException with code 500`() {
        val result = exceptionHTTP500Mock.toNetworkError()

        assertEquals(ErrorType.ServerError, result.error)
    }

    @Test
    fun `toNetworkError should return UnknownError when HttpException with code other than 500`() {
        val result = exceptionHTTP404Mock.toNetworkError()

        assertEquals(ErrorType.UnknownError, result.error)
    }

    @Test
    fun `toNetworkError should return NetworkError when IOException occurs`() {
        val result = exceptionIOMock.toNetworkError()

        assertEquals(ErrorType.NetworkError, result.error)
    }

    @Test
    fun `toNetworkError should return UnknownError for any other Throwable`() {
        val result = exceptionUnknownErrorMock.toNetworkError()

        assertEquals(ErrorType.UnknownError, result.error)
    }
}
