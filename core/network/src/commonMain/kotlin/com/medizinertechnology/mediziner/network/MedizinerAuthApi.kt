package com.medizinertechnology.mediziner.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.encodedPath
import io.ktor.http.takeFrom
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object MedizinerAuthApi {

    private var token: String? = null

    fun updateToken(token: String?) {
        this.token = token
    }

    val client = HttpClient {
        expectSuccess = true
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.HEADERS
            filter { request ->
                request.url.host.contains("ktor.io")
            }
        }
        install(HttpTimeout) {
            val timeout = 30000L
            connectTimeoutMillis = timeout
            requestTimeoutMillis = timeout
            socketTimeoutMillis = timeout
        }
        install(ContentNegotiation) {
            json(Json { isLenient = true; ignoreUnknownKeys = true })
        }
    }

    fun HttpRequestBuilder.medizinerEndPoint(path: String) {
        url {
            takeFrom("http://ec2-13-127-185-238.ap-south-1.compute.amazonaws.com:3001/")
            encodedPath = path
            token?.let {
                header(HttpHeaders.Authorization, "Bearer $it")
            } ?: header(HttpHeaders.ContentType, ContentType.Application.Json)
        }
    }
}