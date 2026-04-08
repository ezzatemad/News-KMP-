package com.example.domain.repository.saerch

import com.example.domain.entities.news.Article

interface SearchRepository {


    suspend fun searchNews(apiKey: String, query: String): List<Article>
}