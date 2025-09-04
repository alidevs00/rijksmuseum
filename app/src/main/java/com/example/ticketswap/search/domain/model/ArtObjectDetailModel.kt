package com.example.ticketswap.search.domain.model

import com.example.ticketswap.search.presentation.util.Constant

data class ArtObjectDetailModel(
    val color: String? = "#000000",
    val webImage: String? = Constant.EMPTY_STRING,
    val label: LabelModel = LabelModel(),
    val objectCollection: List<String>? = listOf("Not available"),
    val objectNumber: String? = "Unknown",
    val hasImage: Boolean? = false,
)

data class LabelModel(
    val title: String? = "Untitled",
    val makerLine: String? = "Unknown",
    val description: String? = "No description available"
)

