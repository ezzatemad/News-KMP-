package com.example.data.di

import com.example.data.db.DriverFactory
import org.koin.dsl.module

actual val platformModule = module {
    single { DriverFactory(get()) }
}