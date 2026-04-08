package com.example.domain.usecases.sources

import com.example.domain.entities.sources.Source
import com.example.domain.repository.sources.SourcesRepository
import kotlinx.coroutines.flow.Flow

class SourcesUseCases(val sourcesRepo: SourcesRepository) {

    fun getSourcesUseCase(apiKey: String, category: String): Flow<List<Source>> {
        return sourcesRepo.getSourcesRepo(apiKey, category)

    }
}