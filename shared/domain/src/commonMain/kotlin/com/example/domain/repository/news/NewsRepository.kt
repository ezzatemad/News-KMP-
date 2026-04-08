package com.example.domain.repository.news

import com.example.domain.entities.news.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getNewsRepository(apiKey: String, sourceName: String): Flow<List<Article>>


}