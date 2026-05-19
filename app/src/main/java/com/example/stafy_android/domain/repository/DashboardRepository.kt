package com.example.stafy_android.domain.repository

import com.example.stafy_android.data.remote.AddActivityRequest
import com.example.stafy_android.data.remote.DashboardResponse
import com.example.stafy_android.data.remote.HourlyRatesResponse
import com.example.stafy_android.data.remote.ProfileResponse
import com.example.stafy_android.data.remote.TimeEntryRequest
import com.example.stafy_android.data.remote.UpdateHourlyRatesRequest
import retrofit2.Response

interface DashboardRepository {
    suspend fun getDashboard(): Response<DashboardResponse>
    suspend fun addTimeEntry(request: TimeEntryRequest): Response<Unit>
    suspend fun deleteTimeEntry(id: Int): Response<Unit>
    suspend fun getProfile(): Response<ProfileResponse>
    suspend fun getHourlyRates(): Response<HourlyRatesResponse>
    suspend fun updateHourlyRates(request: UpdateHourlyRatesRequest): Response<Unit>
    suspend fun addActivity(request: AddActivityRequest): Response<Unit>
    suspend fun deleteActivity(activityId: Int): Response<Unit>
}
