package com.example.data.apiservices

import com.example.data.NEWS_URL
import com.example.data.model.newsdto.NewsResponseDTO
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class SearchServices(private val client: HttpClient) {

    suspend fun searchNews(apiKey: String, query: String): NewsResponseDTO {
        return client.get(NEWS_URL) {
            url {
                parameter("apiKey", apiKey)
                parameter("q", query)
                parameter("searchIn", "title")
                parameter("language", "en")
                parameter("sortBy", "publishedAt")
            }
        }.body()
    }
}