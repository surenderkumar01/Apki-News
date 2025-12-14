package com.example.apkinews.core.domain.useCase

import com.example.apkinews.core.domain.model.Result
import com.example.apkinews.core.domain.repository.repository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class getLetestNewUseCase @Inject constructor(val repository: repository){

     operator fun invoke(apiKey: String, searchQuery: String): Flow<List<Result>> =flow{

       emit( repository.getNews(apiKey,searchQuery))
    }
}