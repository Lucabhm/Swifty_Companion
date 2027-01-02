package de.lbohm.swifty.data.api

import de.lbohm.swifty.data.auth.TokenStorage
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun createHttpClient(engine: HttpClientEngine, storage: TokenStorage): HttpClient = HttpClient(engine) {
    expectSuccess = false
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true
            isLenient = true
            explicitNulls = false
        })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
        connectTimeoutMillis = 10_000
        socketTimeoutMillis = 15_000
    }
    install(Logging) {
        level = LogLevel.HEADERS
        logger = Logger.SIMPLE
    }
    install(Auth) {
        bearer {
            loadTokens {
                storage.load()?.let { token ->
                    BearerTokens(token.accessToken, token.refreshToken)
                }
            }
            sendWithoutRequest { request ->
                request.url.encodedPath.startsWith("/v2")
            }
        }
    }
    defaultRequest {
        url("https://api.intra.42.fr/")
        header(HttpHeaders.Accept, "application/json")
    }
}
