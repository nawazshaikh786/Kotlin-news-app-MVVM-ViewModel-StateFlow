package com.ownnewsapp.viewmodel

import com.ownnewsapp.data.model.Article

sealed class NewsUiState {
    object Loading: NewsUiState()
    data class Success(val articles: List<Article>): NewsUiState()
    data class Error(val msg: String): NewsUiState()

}