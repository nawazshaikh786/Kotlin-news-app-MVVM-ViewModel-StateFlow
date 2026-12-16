package com.ownnewsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ownnewsapp.data.network.Retrofitclient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NewsViewModel: ViewModel() {
    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun fetchNews(){
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val response = Retrofitclient.api.getTopHeadline()

                _uiState.value = NewsUiState.Success(response.articles)

            }catch (e: Exception){
                _uiState.value = NewsUiState.Error("${e.message}")
            }
        }
    }
}