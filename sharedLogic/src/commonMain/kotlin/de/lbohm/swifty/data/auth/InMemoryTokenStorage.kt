package de.lbohm.swifty.data.auth

import de.lbohm.swifty.data.model.TokenResponse

class InMemoryTokenStorage: TokenStorage {
    private var token: TokenResponse? = null

    override fun save(token: TokenResponse) {
        this.token = token
    }
    override fun load(): TokenResponse? {
        return this.token
    }
    override fun clear() {
        this.token = null
    }
}