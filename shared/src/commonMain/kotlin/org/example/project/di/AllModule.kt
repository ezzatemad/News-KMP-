package org.example.project.di

import com.example.data.db.databaseModule
import com.example.data.di.networkmodule.networkModule
import com.example.data.di.platformModule
import com.example.data.di.repositorymodule.repositoryModule
import com.example.presentation.sources.di.useCasModule
import com.example.presentation.sources.di.viewModelModule


val allModules = listOf(
    networkModule,
    repositoryModule,
    useCasModule,
    viewModelModule,
    databaseModule,
    platformModule
)