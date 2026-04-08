package com.example.data.model.sourcedto

import kotlinx.serialization.Serializable

@Serializable
data class SourcesResponseDTO(
    val sources: List<SourceDTO>,
    val status: String
)