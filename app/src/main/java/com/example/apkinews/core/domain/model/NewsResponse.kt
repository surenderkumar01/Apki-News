package com.example.apkinews.core.domain.model

data class NewsResponse(
    val nextPage: String?="",
    val results: List<Result>,
    val status: String?="",
    val totalResults: Int
)