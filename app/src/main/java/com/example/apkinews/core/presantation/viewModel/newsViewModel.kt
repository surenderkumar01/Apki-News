package com.example.apkinews.core.presantation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apkinews.core.domain.model.Result
import com.example.apkinews.core.domain.useCase.getLetestNewUseCase
import com.example.apkinews.core.utils.apiComponents
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class newsViewModel @Inject constructor(private val getletestNewUseCase: getLetestNewUseCase): ViewModel() {
     private val _news = MutableStateFlow<List<Result>>(emptyList())
    val news: StateFlow<List<Result>> = _news
    fun getNew(searchQuery: String) {
        viewModelScope.launch {
            getletestNewUseCase.invoke(apiComponents.API_KEY,searchQuery).collect {
                _news.value=it

//                Log.d("TAGE_1", it.title.toString())
            }
        }
    }

}