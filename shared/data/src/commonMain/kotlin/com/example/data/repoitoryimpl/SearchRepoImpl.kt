package com.example.data.repoitoryimpl

import com.example.data.apiservices.SearchServices
import com.example.data.model.toDomain
import com.example.domain.entities.news.Article
import com.example.domain.repository.saerch.SearchRepository

class SearchRepoImpl(private val searchServices: SearchServices) : SearchRepository {


    override suspend fun searchNews(apiKey: String, query: String): List<Article> {
        val response = searchServices.searchNews(apiKey, query)
        return response.articles?.map { it.toDomain() } ?: listOf()
    }
}