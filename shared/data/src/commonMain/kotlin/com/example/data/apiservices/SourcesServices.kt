package com.example.data.apiservices

import com.example.data.SOURCES_URL
import com.example.data.model.sourcedto.SourcesResponseDTO
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class SourcesServices(private val client: HttpClient) {

    suspend fun getSources(apiKey: String, category: String): SourcesResponseDTO {
        return client.get(SOURCES_URL) {
            url {
                parameter("apiKey", apiKey)
                parameter("category", category)
            }
        }.body()
    }
}