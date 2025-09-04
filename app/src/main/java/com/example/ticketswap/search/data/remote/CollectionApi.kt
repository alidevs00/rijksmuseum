package com.example.ticketswap.search.data.remote


import com.example.ticketswap.search.data.entity.ArtObjectDetailApiResponse
import com.example.ticketswap.search.data.entity.CollectionApiResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CollectionApi {

    @GET("en/collection?key=Pe0mXJfB&ps=35")
    suspend fun getCollection(): CollectionApiResponse

    @GET("en/collection/{objectNumber}?key=Pe0mXJfB")
    suspend fun getArtObjectDetail(
        @Path("objectNumber") objectNumber: String?
    ): ArtObjectDetailApiResponse

}