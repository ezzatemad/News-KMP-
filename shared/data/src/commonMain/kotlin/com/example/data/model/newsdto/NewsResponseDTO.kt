package com.example.data.model.newsdto

import kotlinx.serialization.Serializable

@Serializable
data class NewsResponseDTO(
    val articles: List<ArticleDTO>? = listOf(),
    val status: String? = null,
    val totalResults: Int? = 0
)