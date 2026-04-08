package com.example.data.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import org.example.project.db.NewsDatabase


actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        // يمكنك استخدام "jdbc:sqlite:news.db" لحفظ ملف حقيقي
        val driver: SqlDriver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        try {
            NewsDatabase.Schema.create(driver)
        } catch (e: Exception) {
            // الجداول موجودة بالفعل
        }
        return driver
    }
}