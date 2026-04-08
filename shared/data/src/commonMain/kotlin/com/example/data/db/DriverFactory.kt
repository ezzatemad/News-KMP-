package com.example.data.db

import app.cash.sqldelight.db.SqlDriver
import org.example.project.db.NewsDatabase
import org.koin.dsl.module


expect class DriverFactory {
    fun createDriver(): SqlDriver
}

val databaseModule = module {
    single {
        val driver = get<DriverFactory>().createDriver()
        NewsDatabase(driver)
    }
}