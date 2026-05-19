package com.example.stafy_android.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.stafy_android.data.remote.ActivityRate
import com.example.stafy_android.data.remote.AddActivityRequest
import com.example.stafy_android.data.remote.UpdateHourlyRatesRequest
import com.example.stafy_android.data.remote.UserProfile
import com.example.stafy_android.domain.repository.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ProfileUiState {
    data object Loading : ProfileUiState()
    data class Success(val user: UserProfile) : ProfileUiState()
    data class Error(val message: String) : ProfileUiState()
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: DashboardRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _rates = MutableStateFlow<List<ActivityRate>>(emptyList())
    val rates = _rates.asStateFlow()

    private val _actionError = MutableStateFlow<String?>(null)
    val actionError = _actionError.asStateFlow()

    fun loadProfile() {
        viewModelScope.launch {
            _uiState.value = ProfileUiState.Loading
            try {
                val response = repository.getProfile()
                if (response.isSuccessful && response.body() != null) {
                    val currentUser = response.body()!!.currentUser
                    if (currentUser != null) {
                        _uiState.value = ProfileUiState.Success(currentUser)
                    } else {
                        _uiState.value = ProfileUiState.Error("User data not found")
                    }
                } else {
                    _uiState.value = ProfileUiState.Error(
                        response.message() ?: "Failed to load profile"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = ProfileUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun loadRates() {
        viewModelScope.launch {
            try {
                val response = repository.getHourlyRates()
                if (response.isSuccessful) {
                    _rates.value = response.body()?.rates ?: emptyList()
                }
            } catch (_: Exception) {
                _rates.value = emptyList()
            }
        }
    }

    fun addRate(activityName: String, rate: Double) {
        viewModelScope.launch {
            try {
                val response = repository.addActivity(
                    AddActivityRequest(activityName = activityName, rate = rate)
                )
                if (response.isSuccessful) {
                    loadRates()
                } else {
                    _actionError.value = "Adăugarea a eșuat"
                }
            } catch (e: Exception) {
                _actionError.value = e.message ?: "Eroare la adăugare"
            }
        }
    }

    fun updateRate(id: Int, rate: Double) {
        viewModelScope.launch {
            try {
                val response = repository.updateHourlyRates(
                    UpdateHourlyRatesRequest(activityId = id, rate = rate)
                )
                if (response.isSuccessful) {
                    loadRates()
                } else {
                    _actionError.value = "Actualizarea a eșuat"
                }
            } catch (e: Exception) {
                _actionError.value = e.message ?: "Eroare la actualizare"
            }
        }
    }

    fun deleteRate(id: Int) {
        viewModelScope.launch {
            try {
                val response = repository.deleteActivity(id)
                if (response.isSuccessful) {
                    loadRates()
                } else {
                    _actionError.value = "Ștergerea a eșuat"
                }
            } catch (e: Exception) {
                _actionError.value = e.message ?: "Eroare la ștergere"
            }
        }
    }

    fun clearError() {
        _actionError.value = null
    }
}
