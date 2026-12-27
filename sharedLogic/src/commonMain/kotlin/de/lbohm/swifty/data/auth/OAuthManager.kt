package de.lbohm.swifty.data.auth

import de.lbohm.swifty.data.model.TokenResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.forms.submitForm
import io.ktor.http.URLBuilder
import io.ktor.http.isSuccess
import io.ktor.http.parameters

class OAuthManager(
    private val client: HttpClient,
    private val config: OAuthConfig,
    private val storage: TokenStorage
) {
    fun buildAuthorizeUrl(state: String): String {
        return URLBuilder("https://api.intra.42.fr/oauth/authorize").apply {
            parameters.append("client_id", config.clientID)
            parameters.append("redirect_uri", config.redirectUri)
            parameters.append("response_type", "code")
            parameters.append("scope", "public")
            parameters.append("state", state)
        }.buildString()
    }
    suspend fun exchangeCode(code: String) {
        val response = client.submitForm(
            url = "https://api.intra.42.fr/oauth/token",
            formParameters = parameters {
                append("grant_type", "authorization_code")
                append("client_id", config.clientID)
                append("client_secret", config.clientSecret)
                append("code", code)
                append("redirect_uri", config.redirectUri)
            }
        )

        if (!response.status.isSuccess()) {
            throw IllegalStateException("Notiz laden fehlgeschlagen: ${response.status}")
        }

        val token = response.body<TokenResponse>()
        storage.save(token)
    }
}