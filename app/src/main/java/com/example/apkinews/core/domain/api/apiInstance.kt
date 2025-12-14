package com.example.apkinews.core.domain.api

import com.example.apkinews.core.domain.model.NewsResponse
import com.example.apkinews.core.domain.model.Result
import retrofit2.http.GET
import retrofit2.http.Query

interface apiInstance {
        @GET("latest")
        suspend fun getLatestNews(
            @Query("apikey") apiKey: String,
            @Query("q") query: String
        ): NewsResponse


}