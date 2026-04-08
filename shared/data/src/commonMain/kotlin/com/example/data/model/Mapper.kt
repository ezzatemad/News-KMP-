package com.example.data.model

import com.example.data.model.newsdto.ArticleDTO
import com.example.data.model.sourcedto.SourceDTO
import com.example.domain.entities.news.Article
import com.example.domain.entities.sources.Source


fun SourceDTO.toDomain(): Source {
    return Source(
        category = this.category,
        country = this.country,
        description = this.description,
        id = this.id,
        language = this.language,
        name = this.name,
        url = this.url
    )
}

fun ArticleDTO.toDomain(): Article {
    return Article(
        description = this.description,
        author = this.author,
        content = this.content,
        source = this.source?.toDomain(),
        publishedAt = this.publishedAt,
        title = this.title,
        url = this.url,
        urlToImage = this.urlToImage
    )
}