package com.example.ticketswap.search.presentation.screens.detail_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ticketswap.search.domain.model.ArtObjectDetailModel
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
class DetailScreenViewModel @Inject constructor(
    private val collectionRepository: CollectionRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(DetailScreenState())
    val state = _state.asStateFlow()

    internal fun getArtObjectDetails(objectNumber: String?) {
        viewModelScope.launch {
            collectionRepository.getArtObjectDetail(objectNumber)
                .onRight { result ->
                    collectionRepository.saveLocalArtObjectDetail(result)
                    updateState(result)
                    sendEvent(Toast("Data loaded successfully"))
                }
                .onLeft { error ->
                    handleError(error.error, objectNumber)
                }
        }
    }

    private fun updateState(
        artObject: ArtObjectDetailModel? = null,
        errorMessage: String? = null
    ) {
        _state.value = _state.value.copy(
            artObject = artObject ?: _state.value.artObject,
            isLoading = false,
            errorMessage = errorMessage
        )
    }

    private fun handleError(error: ErrorType, objectNumber: String?) {
        viewModelScope.launch {
            val errorMessage = when (error) {
                ServerError -> "Server error"
                NetworkError -> "Network error"
                UnknownError -> "Unknown error"
            }
            updateState(
                errorMessage = errorMessage,
                artObject = collectionRepository.getLocalArtObjectDetail(objectNumber)
            )
            sendEvent(Toast(errorMessage))
        }
    }
}