package com.example.apkinews.core.domain.repository

import com.example.apkinews.core.domain.model.Result

interface repository {

    suspend fun getNews(apiKey: String, searchQuery: String):  List<Result>
}