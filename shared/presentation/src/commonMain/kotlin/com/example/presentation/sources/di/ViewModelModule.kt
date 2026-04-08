package com.example.presentation.sources.di

import com.example.presentation.sources.sources.SourcesViewModel
import org.koin.dsl.module


val viewModelModule = module {

    factory {
        SourcesViewModel(get(), get(), get())
    }

}