package com.example.stafy_android.data.remote

import com.google.gson.annotations.SerializedName

data class DashboardResponse(
    @SerializedName("total_hours")
    val totalHours: Double?,
    @SerializedName("total_gross_salary")
    val totalMoney: Double?,
    @SerializedName("time_entries")
    val history: List<TimeEntry>?,
    @SerializedName("hourly_rates")
    val hourlyRates: List<HourlyRate>?,
    @SerializedName("rates_map")
    val ratesMap: Map<String, Double>?,
    @SerializedName("activity_gross")
    val activityGross: Map<String, Double>?,
    @SerializedName("hourly_average")
    val hourlyAverage: Double?,
    @SerializedName("user_info")
    val userInfo: UserInfo?
) {
    val activities: List<ActivityData>
        get() {
            if (activityGross == null || ratesMap == null) return emptyList()
            return activityGross.mapNotNull { (name, gross) ->
                val rate = ratesMap[name] ?: return@mapNotNull null
                val hours = if (rate > 0) gross / rate else 0.0
                ActivityData(name = name, hours = hours)
            }
        }
}

data class UserInfo(
    val id: Int?,
    @SerializedName("first_name")
    val firstName: String?,
    @SerializedName("last_name")
    val lastName: String?,
    val email: String?,
    val role: String?
)

data class ActivityData(
    val name: String,
    val hours: Double
)

data class TimeEntry(
    val id: Int?,
    @SerializedName("activity_date")
    val date: String,
    @SerializedName("activity_name")
    val activityName: String,
    @SerializedName("activity_hours")
    val hours: Double,
    @SerializedName("rate_hour")
    val rate: Double,
    @SerializedName("time_start")
    val startTime: String?,
    @SerializedName("time_end")
    val stopTime: String?
)

data class TimeEntryRequest(
    @SerializedName("time_start")
    val timeStart: String,
    @SerializedName("time_end")
    val timeEnd: String,
    val activity: String
)

data class UserProfile(
    val id: Int?,
    @SerializedName("first_name")
    val firstName: String?,
    @SerializedName("last_name")
    val lastName: String?,
    val email: String?,
    val role: String?,
    @SerializedName("created_at")
    val createdAt: String?,
    @SerializedName("is_active")
    val isActive: Boolean?
)

data class HourlyRate(
    @SerializedName("hourly_rate_gross")
    val rate: Double,
    @SerializedName("activity_id")
    val activityId: Int?,
    @SerializedName("activity_name")
    val activityName: String
)

data class ProfileResponse(
    @SerializedName("current_user")
    val currentUser: UserProfile?
)

data class HourlyRatesResponse(
    val rates: List<ActivityRate>?
)

data class ActivityRate(
    @SerializedName("activity_id")
    val id: Int?,
    @SerializedName("activity_name")
    val activityName: String,
    @SerializedName("hourly_rate_gross")
    val rate: Double
)

data class UpdateHourlyRatesRequest(
    @SerializedName("activity_id")
    val activityId: Int,
    @SerializedName("hourly_rate_gross")
    val rate: Double,
)

data class AddActivityRequest(
    @SerializedName("activity_name")
    val activityName: String,
    @SerializedName("hourly_rate_gross")
    val rate: Double
)
