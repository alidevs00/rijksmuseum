package com.example.ticketswap

import com.example.ticketswap.search.data.entity.ArtObjectDetailApiResponse
import com.example.ticketswap.search.data.entity.ArtObjectDetailEntity
import com.example.ticketswap.search.data.entity.ArtObjectEntity
import com.example.ticketswap.search.data.entity.CollectionApiResponse
import com.example.ticketswap.search.data.entity.ColorEntity
import com.example.ticketswap.search.data.entity.LabelEntity
import com.example.ticketswap.search.data.entity.WebImageEntity
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
import com.example.ticketswap.search.domain.model.ArtObjectModel
import com.example.ticketswap.search.domain.model.LabelModel
import com.example.ticketswap.search.presentation.util.Constant
import okhttp3.ResponseBody
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

internal val artObjectDetailModelMock = ArtObjectDetailModel(
    objectNumber = "Unknown",
    webImage = Constant.EMPTY_STRING,
    objectCollection = listOf("Not available"),
    color = "#000000",
    label = LabelModel(
        title = "Untitled",
        makerLine = "Unknown",
        description = "No description available"
    ),
    hasImage = false
)

internal val artObjectDetailEntityMock = ArtObjectDetailEntity(
    objectNumber = "Unknown",
    webImage = WebImageEntity(url = ""),
    objectCollection = listOf("Not available"),
    colors = listOf(ColorEntity(hex = "#000000")),
    label = LabelEntity(
        title = "Untitled",
        makerLine = "Unknown",
        description = "No description available"
    ),
    hasImage = false
)

internal val artObjectDetailApiResponseMock = ArtObjectDetailApiResponse(
    artObject = artObjectDetailEntityMock
)

internal val artObjectEntityListMock = listOf(
    ArtObjectEntity(objectNumber = "1", title = "Art Piece 1"),
    ArtObjectEntity(objectNumber = "2", title = "Art Piece 2")
)

internal val collectionApiResponseMock = CollectionApiResponse(
    artObjects = artObjectEntityListMock
)

val mockApiResponse = listOf(
    ArtObjectModel(objectNumber = "1", title = "Art Piece 1"),
    ArtObjectModel(objectNumber = "2", title = "Art Piece 2")
)


internal val networkErrorMessageMock = "Network error"

val labelEntityMock =
    LabelEntity(title = "Title", makerLine = "Maker", description = "Description")
val artObjectMock = ArtObjectDetailEntity(
    objectNumber = "1",
    webImage = WebImageEntity(url = "https://image.url"),
    objectCollection = listOf("Painting", "Portrait"),
    colors = listOf(ColorEntity(hex = "#FFFFFF")),
    label = labelEntityMock,
    hasImage = true
)
val apiResponseMock = ArtObjectDetailApiResponse(artObject = artObjectMock)

val exceptionNetworkErrorMock = Exception("Network error")
val exceptionUnknownErrorMock = Exception("Unknown error")
val exceptionIOMock = IOException("Network error")
val exceptionHTTP404Mock =
    HttpException(Response.error<Any>(404, okhttp3.ResponseBody.create(null, "")))
val exceptionHTTP500Mock = HttpException(Response.error<Any>(500, ResponseBody.create(null, "")))
val exceptionHTTP400Mock = HttpException(Response.error<Any>(400, ResponseBody.create(null, "")))




internal val artObjectsListMock = listOf(ArtObjectModel("1", "Starry Night"))
internal val objectNumberMock = "1"

