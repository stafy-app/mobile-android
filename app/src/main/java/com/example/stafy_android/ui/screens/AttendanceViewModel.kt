package com.example.stafy_android.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.stafy_android.data.remote.ActivityRate
import com.example.stafy_android.data.remote.TimeEntryRequest
import com.example.stafy_android.domain.repository.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AttendanceUiState {
    data object Idle : AttendanceUiState()
    data object Loading : AttendanceUiState()
    data object Success : AttendanceUiState()
    data class Error(val message: String) : AttendanceUiState()
}

@HiltViewModel
class AttendanceViewModel @Inject constructor(
    private val dashboardRepository: DashboardRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AttendanceUiState>(AttendanceUiState.Idle)
    val uiState: StateFlow<AttendanceUiState> = _uiState.asStateFlow()

    private val _activities = MutableStateFlow<List<ActivityRate>>(emptyList())
    val activities: StateFlow<List<ActivityRate>> = _activities.asStateFlow()

    fun loadActivities() {
        viewModelScope.launch {
            try {
                val response = dashboardRepository.getHourlyRates()
                if (response.isSuccessful) {
                    val rates = response.body()?.rates ?: emptyList()
                    _activities.value = rates
                }
            } catch (e: Exception) {
                _activities.value = emptyList()
            }
        }
    }

    fun saveTimeEntry(request: TimeEntryRequest) {
        viewModelScope.launch {
            _uiState.value = AttendanceUiState.Loading
            try {
                val response = dashboardRepository.addTimeEntry(request)
                if (response.isSuccessful) {
                    _uiState.value = AttendanceUiState.Success
                } else {
                    _uiState.value = AttendanceUiState.Error(
                        response.message() ?: "Failed to save entry"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = AttendanceUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun resetState() {
        _uiState.value = AttendanceUiState.Idle
    }
}
