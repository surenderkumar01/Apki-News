package com.example.apkinews.core.presantation.newScreen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.apkinews.core.presantation.newScreen.screenComponents.NewsCard
import com.example.apkinews.core.presantation.newScreen.screenComponents.NewsSearchBar
import com.example.apkinews.core.presantation.viewModel.newsViewModel
import com.example.apkinews.ui.theme.blue


@Composable
fun Dashkboard(navController: NavController, viewModel: newsViewModel= hiltViewModel()) {
    var searchQuery by remember { mutableStateOf("") }
    val getNews by viewModel.news.collectAsState()
    LaunchedEffect(searchQuery) {
        if (searchQuery.isBlank()) {
            viewModel.getNew("india")
        } else {
            viewModel.getNew(searchQuery)
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(blue)
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            NewsSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onSearchClick = {}
            )


            LazyColumn {
                items(
                    items = getNews,
                    key = { it.article_id ?: it.link ?: it.hashCode() }
                ) { result ->
                    NewsCard(result,navController)
                }
            }

//            LazyColumn {
//                items(getNews){result->
//
//                    NewsCard(result)
//                }
//            }
        }
    }
}