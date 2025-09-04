package com.example.ticketswap.search.presentation.screens.search_screen

import com.example.ticketswap.search.domain.model.ArtObjectModel

data class SearchScreenState (
    val artObjects: List<ArtObjectModel> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
