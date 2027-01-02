package de.lbohm.swifty.data.api

import de.lbohm.swifty.data.model.User
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse

class FtApiClient(private val client: HttpClient) {
    suspend fun getUser(login: String): User {
        val response: HttpResponse = client.get("v2/users/$login")

        return response.body()
    }
    suspend fun getMe(): User {
        val response: HttpResponse = client.get("v2/me")

        return response.body()
    }
}