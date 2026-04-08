package com.example.data.di

import com.example.data.db.DriverFactory
import org.koin.dsl.module

actual val platformModule = module {
    // في iOS ننشئ كلاس DriverFactory بدون بارامترات
    single { DriverFactory() }
}