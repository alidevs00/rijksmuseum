package com.example.ticketswap.search.presentation.screens.search_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ticketswap.search.domain.model.ArtObjectModel
import com.example.ticketswap.search.domain.model.ErrorType
import com.example.ticketswap.search.domain.model.ErrorType.NetworkError
import com.example.ticketswap.search.domain.model.ErrorType.ServerError
import com.example.ticketswap.search.domain.model.ErrorType.UnknownError
import com.example.ticketswap.search.domain.repository.CollectionRepository
import com.example.ticketswap.search.presentation.util.Event.Toast
import com.example.ticketswap.search.presentation.util.EventBus.sendEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchScreenViewModel @Inject constructor(
    private val collectionRepository: CollectionRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(SearchScreenState())
    val state = _state.asStateFlow()

    internal fun getArtObjects() {
        viewModelScope.launch {
            collectionRepository.getArtObjects()
                .onRight { result ->
                    updateState(
                        artObjects = result,
                    )
                    sendEvent(Toast("Data loaded successfully"))
                }
                .onLeft { error ->
                    handleError(error.error)
                }
        }
    }

    private fun handleError(error: ErrorType) {
        viewModelScope.launch {
            val errorMessage = when (error) {
                ServerError -> "Server error"
                NetworkError -> "Network error"
                UnknownError -> "Unknown error"
            }
            updateState(
                errorMessage = errorMessage
            )
            sendEvent(Toast(errorMessage))
        }
    }

    private fun updateState(
        artObjects: List<ArtObjectModel>? = null,
        errorMessage: String? = null
    ) {
        _state.value = _state.value.copy(
            artObjects = artObjects ?: _state.value.artObjects,
            isLoading = false,
            errorMessage = errorMessage
        )
    }
}