package com.example.ticketswap.search.data.repository

import arrow.core.Either
import com.example.ticketswap.search.data.mapper.toModel
import com.example.ticketswap.search.data.mapper.toNetworkError
import com.example.ticketswap.search.data.remote.CollectionApi
import com.example.ticketswap.search.domain.model.ApiError
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
import com.example.ticketswap.search.domain.model.ArtObjectModel
import com.example.ticketswap.search.domain.repository.CollectionRepository
import javax.inject.Inject

class CollectionRepositoryImpl @Inject constructor(
    private val collectionApi: CollectionApi
) : CollectionRepository {

    internal val artObjectDetailList: MutableList<ArtObjectDetailModel> = mutableListOf()

    override suspend fun getArtObjects(): Either<ApiError, List<ArtObjectModel>> =
        Either.catch {
            collectionApi.getCollection().toModel()
        }.mapLeft { it.toNetworkError() }

    override suspend fun getArtObjectDetail(objectNumber: String?): Either<ApiError, ArtObjectDetailModel> =
        Either.catch {
            collectionApi.getArtObjectDetail(objectNumber).toModel()
        }.mapLeft { it.toNetworkError() }

    override suspend fun saveLocalArtObjectDetail(artObjectDetail: ArtObjectDetailModel) {
        artObjectDetailList.add(artObjectDetail)
    }

    override suspend fun getLocalArtObjectDetail(objectNumber: String?): ArtObjectDetailModel =
        artObjectDetailList.find {
            it.objectNumber == objectNumber
        } ?: ArtObjectDetailModel()

}