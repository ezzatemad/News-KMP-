package com.example.data.model.newsdto

import com.example.data.model.sourcedto.SourceDTO
import com.example.domain.entities.sources.Source
import kotlinx.serialization.Serializable

@Serializable
data class ArticleDTO(
    val author: String? = null,
    val content: String? = null,
    val description: String? = null,
    val publishedAt: String? = null,
    val source: SourceDTO? = null,
    val title: String? = null,
    val url: String? = null,
    val urlToImage: String? = null
)