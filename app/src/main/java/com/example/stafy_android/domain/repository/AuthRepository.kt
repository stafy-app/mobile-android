package com.example.stafy_android.domain.repository

import com.example.stafy_android.data.remote.AuthResponse
import com.example.stafy_android.data.remote.RegisterRequest
import retrofit2.Response

interface AuthRepository {
    suspend fun login(username: String, password: String): Response<AuthResponse>
    suspend fun register(request: RegisterRequest): Response<AuthResponse>
}
