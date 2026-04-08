package org.example.project.ui

import com.example.domain.entities.sources.Source
import kotlinx.serialization.Serializable


@Serializable
data class DetailsRoute(
    val author: String?,
    val content: String?,
    val description: String?,
    val publishedAt: String?,
    val title: String?,
    val url: String?,
    val urlToImage: String?
)


@Serializable
data class NewsRoute(val category: String)

// للشاشات التي لا تأخذ بارامترات نستخدم object
@Serializable
object CategoriesRoute

@Serializable
object SettingsRoute