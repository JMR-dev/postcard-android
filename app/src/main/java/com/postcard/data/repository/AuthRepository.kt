package com.postcard.data.repository

import com.postcard.data.auth.AuthTokenManager
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val httpClient: HttpClient,
    private val authTokenManager: AuthTokenManager
) {

    suspend fun login(request: LoginRequest): Result<AuthResponse> {
        return try {
            val response: AuthResponse = httpClient.post("/api/auth/login") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }.body()
            
            authTokenManager.saveToken(response.token)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(request: RegisterRequest): Result<AuthResponse> {
        return try {
            val response: AuthResponse = httpClient.post("/api/auth/register") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }.body()
            
            authTokenManager.saveToken(response.token)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun logout() {
        authTokenManager.clearToken()
    }
    
    fun isLoggedIn(): Boolean {
        return authTokenManager.getToken() != null
    }
}

@Serializable
data class AuthResponse(
    val token: String,
    val userId: String,
    val username: String,
    val displayName: String,
    val avatarUrl: String? = null
)

@Serializable
data class LoginRequest(
    val username: String,
    val passwordHash: String // Usually frontend sends hash, but we'll send password based on spec, assuming standard password field for simplicity
)

@Serializable
data class RegisterRequest(
    val username: String,
    val displayName: String,
    val passwordHash: String 
)
