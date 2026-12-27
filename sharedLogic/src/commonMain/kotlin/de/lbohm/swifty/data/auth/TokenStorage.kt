package de.lbohm.swifty.data.auth

import de.lbohm.swifty.data.model.TokenResponse

interface TokenStorage {
    fun save(token: TokenResponse)
    fun load(): TokenResponse?
    fun clear()
}