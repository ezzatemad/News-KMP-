package com.example.data.di.networkmodule

import com.example.data.BASE_URL
import com.example.data.apiservices.NewsServices
import com.example.data.apiservices.SearchServices
import com.example.data.apiservices.SourcesServices
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module


val networkModule = module {


    val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        explicitNulls = true
        coerceInputValues = true
    }


    single {
        HttpClient {
            install(ContentNegotiation) {
                json(json)
            }
            defaultRequest {
                url(BASE_URL)
            }

        }
    }
    single {
        SourcesServices(get())
    }
    single {
        NewsServices(get())
    }
    single {
        SearchServices(get())
    }
}
