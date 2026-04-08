package com.example.domain.usecases.news

import com.example.domain.entities.news.Article
import com.example.domain.repository.news.NewsRepository
import kotlinx.coroutines.flow.Flow

class NewsUseCase(private val newsRepository: NewsRepository) {

    suspend fun getNewsUseCase(apiKey: String, sourceName: String): Flow<List<Article>> {
        return newsRepository.getNewsRepository(apiKey, sourceName)
    }

}