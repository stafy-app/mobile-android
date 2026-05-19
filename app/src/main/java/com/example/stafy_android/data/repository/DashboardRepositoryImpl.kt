package com.example.stafy_android.data.repository

import com.example.stafy_android.data.remote.AddActivityRequest
import com.example.stafy_android.data.remote.ApiService
import com.example.stafy_android.data.remote.DashboardResponse
import com.example.stafy_android.data.remote.HourlyRatesResponse
import com.example.stafy_android.data.remote.ProfileResponse
import com.example.stafy_android.data.remote.TimeEntryRequest
import com.example.stafy_android.data.remote.UpdateHourlyRatesRequest
import com.example.stafy_android.domain.repository.DashboardRepository
import retrofit2.Response
import javax.inject.Inject

class DashboardRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : DashboardRepository {
    override suspend fun getDashboard(): Response<DashboardResponse> {
        return apiService.getDashboard()
    }

    override suspend fun addTimeEntry(request: TimeEntryRequest): Response<Unit> {
        return apiService.addTimeEntry(request)
    }

    override suspend fun deleteTimeEntry(id: Int): Response<Unit> {
        return apiService.deleteTimeEntry(id)
    }

    override suspend fun getProfile(): Response<ProfileResponse> {
        return apiService.getProfile()
    }

    override suspend fun getHourlyRates(): Response<HourlyRatesResponse> {
        return apiService.getHourlyRates()
    }

    override suspend fun updateHourlyRates(request: UpdateHourlyRatesRequest): Response<Unit> {
        return apiService.updateHourlyRates(request)
    }

    override suspend fun addActivity(request: AddActivityRequest): Response<Unit> {
        return apiService.addActivity(request)
    }

    override suspend fun deleteActivity(activityId: Int): Response<Unit> {
        return apiService.deleteActivity(activityId)
    }
}
