package com.example.data.di

// shared/src/desktopMain/kotlin/di/PlatformModule.desktop.kt

import com.example.data.db.DriverFactory
import org.koin.dsl.module

actual val platformModule = module {
    single { DriverFactory() }
}