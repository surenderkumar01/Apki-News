package com.example.apkinews.core.data.repositoryImp

import android.util.Log
import com.example.apkinews.core.domain.api.apiInstance
import com.example.apkinews.core.domain.model.Result
import com.example.apkinews.core.domain.repository.repository
import javax.inject.Inject

    class repositoryImp @Inject constructor(val apiInstance: apiInstance) : repository {
        override suspend fun getNews(apiKey: String, searchQuery: String): List<Result>   {

    //        Log.d("TAGE_1", it.title.toString())
            val  data= apiInstance.getLatestNews(apiKey, searchQuery)
//            Log.d("TAGE_1", data.pubDate.toString())
            Log.d("TAGE_1", data.results.size .toString())
//            Log.d("TAGE_1", data.title.toString())
//            Log.d("TAGE_8", data.results.get(0).title.toString())
            return data.results
        }
    }