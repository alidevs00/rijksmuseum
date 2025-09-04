package com.example.ticketswap.search.data.mapper

import com.example.ticketswap.search.data.entity.ArtObjectDetailApiResponse
import com.example.ticketswap.search.data.entity.CollectionApiResponse
import com.example.ticketswap.search.domain.model.ApiError
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
import com.example.ticketswap.search.domain.model.ArtObjectModel
import com.example.ticketswap.search.domain.model.ErrorType
import com.example.ticketswap.search.domain.model.LabelModel
import retrofit2.HttpException
import java.io.IOException

fun CollectionApiResponse.toModel(): List<ArtObjectModel> =
    this.let { apiResponse ->
        apiResponse.artObjects.map {
            ArtObjectModel(
                objectNumber = it.objectNumber,
                title = it.title,
            )
        }
    }

fun ArtObjectDetailApiResponse.toModel(): ArtObjectDetailModel =
    this.let { apiResponse ->
        ArtObjectDetailModel(
            objectNumber = apiResponse.artObject.objectNumber,
            webImage = apiResponse.artObject.webImage.url,
            objectCollection = apiResponse.artObject.objectCollection,
            color = apiResponse.artObject.colors[0].hex,
            label = LabelModel(
                title = apiResponse.artObject.label.title,
                makerLine = apiResponse.artObject.label.makerLine,
                description = apiResponse.artObject.label.description
            ),
            hasImage = apiResponse.artObject.hasImage,
        )
    }


fun Throwable.toNetworkError(): ApiError {
    val error = when (this) {
        is HttpException -> {
            if (code() == 500) {
                ErrorType.ServerError
            } else {
                ErrorType.UnknownError
            }
        }

        is IOException -> {
            ErrorType.NetworkError
        }

        else -> {
            ErrorType.UnknownError
        }
    }
    return ApiError(error = error, t = this)
}


