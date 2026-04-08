package com.example.presentation.sources.di

import com.example.domain.usecases.news.NewsUseCase
import com.example.domain.usecases.search.SearchNewsUseCase
import com.example.domain.usecases.sources.SourcesUseCases
import com.example.presentation.sources.sources.SourcesState
import org.koin.dsl.module


val useCasModule = module {

    factory {
        SourcesUseCases(get())
    }

    factory {
        NewsUseCase(get())
    }

    factory {
        SearchNewsUseCase(get())
    }
}