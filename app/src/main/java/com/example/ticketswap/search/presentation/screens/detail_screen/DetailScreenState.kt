package com.example.ticketswap.search.presentation.screens.detail_screen

import com.example.ticketswap.search.domain.model.ArtObjectDetailModel

data class DetailScreenState(
    val artObject: ArtObjectDetailModel = ArtObjectDetailModel(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
