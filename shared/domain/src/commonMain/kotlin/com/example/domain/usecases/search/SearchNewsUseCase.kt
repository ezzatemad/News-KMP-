package com.example.domain.usecases.search

import com.example.domain.entities.news.Article
import com.example.domain.repository.news.NewsRepository
import com.example.domain.repository.saerch.SearchRepository

class SearchNewsUseCase(private val searchRepository: SearchRepository) {



    suspend fun searchNewsUseCase(apiKey: String, query: String): List<Article> {
        return searchRepository.searchNews(apiKey, query)
    }
}