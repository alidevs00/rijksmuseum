package com.example.ticketswap.search.domain.repository

import arrow.core.Either
import com.example.ticketswap.search.domain.model.ApiError
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
import com.example.ticketswap.search.domain.model.ArtObjectModel

interface CollectionRepository {
    suspend fun getArtObjects(): Either<ApiError, List<ArtObjectModel>>
    suspend fun getArtObjectDetail(objectNumber: String?): Either<ApiError, ArtObjectDetailModel>
    suspend fun saveLocalArtObjectDetail(artObjectDetail: ArtObjectDetailModel)
    suspend fun getLocalArtObjectDetail(objectNumber: String?): ArtObjectDetailModel
}