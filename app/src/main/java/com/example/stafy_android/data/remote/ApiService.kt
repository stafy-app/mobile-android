package com.example.stafy_android.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @FormUrlEncoded
    @POST("auth/login")
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @GET("dashboard/employee")
    suspend fun getDashboard(): Response<DashboardResponse>

    @POST("dashboard/employee/time-entry")
    suspend fun addTimeEntry(@Body request: TimeEntryRequest): Response<Unit>

    @DELETE("dashboard/employee/time-entry/{id}")
    suspend fun deleteTimeEntry(@Path("id") id: Int): Response<Unit>

    @GET("api/users/me/settings/profile")
    suspend fun getProfile(): Response<ProfileResponse>

    @GET("api/users/me/settings/hourly-rates")
    suspend fun getHourlyRates(): Response<HourlyRatesResponse>

    @PATCH("api/users/me/settings/hourly-rates")
    suspend fun updateHourlyRates(@Body request: UpdateHourlyRatesRequest): Response<Unit>

    @POST("api/users/me/settings/activities")
    suspend fun addActivity(@Body request: AddActivityRequest): Response<Unit>

    @DELETE("api/users/me/settings/activities/{id}")
    suspend fun deleteActivity(@Path("id") id: Int): Response<Unit>
}
