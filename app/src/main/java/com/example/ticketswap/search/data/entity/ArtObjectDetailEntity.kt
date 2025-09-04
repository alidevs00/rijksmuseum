package com.example.ticketswap.search.data.entity

data class ArtObjectDetailApiResponse(
    val artObject: ArtObjectDetailEntity
)

data class ArtObjectDetailEntity(
    val objectNumber: String,
    val webImage: WebImageEntity,
    val colors: List<ColorEntity>,
    val objectCollection: List<String>,
    val hasImage: Boolean,
    val label: LabelEntity,
)

data class WebImageEntity(
    val url: String
)

data class ColorEntity(
    val hex: String
)

data class LabelEntity(
    val title: String,
    val makerLine: String,
    val description: String,
)
