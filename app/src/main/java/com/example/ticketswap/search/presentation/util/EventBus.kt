package com.example.ticketswap.search.presentation.util

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

object EventBus {
    private val _eventFlow = MutableSharedFlow<Event>()
    val eventFlow = _eventFlow.asSharedFlow()

    suspend fun sendEvent(event: Event) {
        _eventFlow.emit(event)
    }
}

sealed interface Event {
    data class Toast(val message: String) : Event
}