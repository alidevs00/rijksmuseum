package com.example.ticketswap.search.domain.model

data class ApiError(
    val error: ErrorType,
    val t: Throwable? = null
)

enum class ErrorType(val message: String) {
    ServerError("Server Error"),
    NetworkError("Network Error"),
    UnknownError("Unknown Error")
}