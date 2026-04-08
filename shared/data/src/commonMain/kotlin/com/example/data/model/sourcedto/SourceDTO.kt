package com.example.data.model.sourcedto

import kotlinx.serialization.Serializable

@Serializable
data class SourceDTO(
    val category: String? = null,
    val country: String? = null,
    val description: String? = null,
    val id: String? = null,
    val language: String? = null,
    val name: String? = null,
    val url: String? = null
)