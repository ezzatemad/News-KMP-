package com.example.presentation.sources.sources

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecases.news.NewsUseCase
import com.example.domain.usecases.search.SearchNewsUseCase
import com.example.domain.usecases.sources.SourcesUseCases
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SourcesViewModel(
    private val sourcesUseCases: SourcesUseCases,
    private val newsUseCase: NewsUseCase,
    private val searchNewsUseCase: SearchNewsUseCase
) : ViewModel() {

    private val _sourceState = MutableStateFlow<SourcesState>(SourcesState.Idle)
    val sourceState: StateFlow<SourcesState> = _sourceState

    fun handelIntent(intent: SourcesIntent) {
        when (intent) {
            is SourcesIntent.LoadSources -> fetchSources(intent.category)
            is SourcesIntent.LoadNews -> fetchNews(intent.sourceName)
            is SourcesIntent.SearchNews -> searchNews(intent.query)
        }
    }

    private fun fetchSources(category: String) {
        viewModelScope.launch {
            if (_sourceState.value is SourcesState.Idle) {
                _sourceState.value = SourcesState.Loading
            }

            try {
                sourcesUseCases.getSourcesUseCase(API_KEY, category).collect { sourcesList ->
                    if (sourcesList.isNotEmpty()) {
                        _sourceState.value = SourcesState.SourcesSuccess(sourcesList)
                    }
                }
            } catch (e: Exception) {
                if (_sourceState.value !is SourcesState.SourcesSuccess) {
                    _sourceState.value = SourcesState.Error(e.message ?: "Failed to load sources")
                }
            }
        }
    }

    private fun fetchNews(sourceName: String) {
        viewModelScope.launch {
            try {
                newsUseCase.getNewsUseCase(API_KEY, sourceName).collect { articles ->
                    if (articles.isNotEmpty()) {
                        _sourceState.value = SourcesState.NewsSuccess(articles)
                    }
                }
            } catch (e: Exception) {
                if (_sourceState.value !is SourcesState.NewsSuccess) {
                    _sourceState.value = SourcesState.Error(e.message ?: "Failed to load news")
                }
            }
        }
    }

    private fun searchNews(query: String) {
        if (query.isBlank()) return

        viewModelScope.launch {
            _sourceState.value = SourcesState.Loading
            try {
                val articles = searchNewsUseCase.searchNewsUseCase(API_KEY, query)
                _sourceState.value = SourcesState.NewsSuccess(articles)
            } catch (e: Exception) {
                _sourceState.value = SourcesState.Error(e.message ?: "Search failed")
            }
        }
    }
}

val API_KEY = "842b4988572548c0869015b30794090f"