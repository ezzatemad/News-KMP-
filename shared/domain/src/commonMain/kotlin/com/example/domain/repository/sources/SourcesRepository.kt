package com.example.domain.repository.sources

import com.example.domain.entities.sources.Source
import kotlinx.coroutines.flow.Flow

interface SourcesRepository {

    fun getSourcesRepo(apiKey: String, category: String): Flow<List<Source>>
}