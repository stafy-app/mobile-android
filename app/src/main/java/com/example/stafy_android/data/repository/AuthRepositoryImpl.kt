package com.example.stafy_android.data.repository

import com.example.stafy_android.data.remote.ApiService
import com.example.stafy_android.data.remote.AuthResponse
import com.example.stafy_android.data.remote.RegisterRequest
import com.example.stafy_android.domain.repository.AuthRepository
import retrofit2.Response
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : AuthRepository {
    override suspend fun login(username: String, password: String): Response<AuthResponse> {
        return apiService.login(username, password)
    }

    override suspend fun register(request: RegisterRequest): Response<AuthResponse> {
        return apiService.register(request)
    }
}
