package com.example.presentation.sources.sources

sealed class SourcesIntent {

    data class LoadSources(val category: String) : SourcesIntent()
    data class LoadNews(val sourceName: String) : SourcesIntent()

    data class SearchNews(val query: String) : SourcesIntent()

}