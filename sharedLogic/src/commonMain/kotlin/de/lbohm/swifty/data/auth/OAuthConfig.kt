package de.lbohm.swifty.data.auth

data class OAuthConfig(
    val clientID: String,
    val clientSecret: String,
    val redirectUri: String
)
