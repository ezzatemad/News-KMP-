package com.example.data.apiservices

import com.example.data.NEWS_URL
import com.example.data.model.newsdto.ArticleDTO
import com.example.data.model.newsdto.NewsResponseDTO
import com.example.domain.entities.news.NewsResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class NewsServices(private val client: HttpClient) {


    suspend fun getNews(apiKey: String, sourceName: String): NewsResponseDTO {

        return client.get(NEWS_URL) {
            url {
                parameter("apiKey", apiKey)
                parameter("q", sourceName)
            }
        }.body()
    }
}