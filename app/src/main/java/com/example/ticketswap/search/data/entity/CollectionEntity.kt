package com.example.ticketswap.search.data.entity

data class ArtObjectEntity(
    val objectNumber: String,
    val title: String,
)

data class CollectionApiResponse(
    val artObjects: List<ArtObjectEntity>
)
