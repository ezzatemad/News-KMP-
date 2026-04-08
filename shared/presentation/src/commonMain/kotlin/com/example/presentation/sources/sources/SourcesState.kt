package com.example.presentation.sources.sources

import com.example.domain.entities.news.Article
import com.example.domain.entities.sources.Source

sealed class SourcesState {

    object Idle : SourcesState()
    object Loading : SourcesState()
    data class SourcesSuccess(val sourcesList: List<Source>) : SourcesState()
    data class NewsSuccess(val newsList: List<Article>) : SourcesState()
    data class Error(val errorMessage: String) : SourcesState()
}
