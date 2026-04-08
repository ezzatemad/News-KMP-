package com.example.data.di.repositorymodule

import com.example.data.repoitoryimpl.NewsRepoImpl
import com.example.data.repoitoryimpl.SearchRepoImpl
import com.example.data.repoitoryimpl.SourcesRepoImpl
import com.example.domain.repository.news.NewsRepository
import com.example.domain.repository.saerch.SearchRepository
import com.example.domain.repository.sources.SourcesRepository
import org.koin.dsl.module


val repositoryModule = module {

    single<SourcesRepository> {
        SourcesRepoImpl(get(), get())
    }

    single<NewsRepository> {
        NewsRepoImpl(get(), get())
    }

    single<SearchRepository> {
        SearchRepoImpl(get())
    }
}