package com.example.stafy_android.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.stafy_android.data.remote.TimeEntry
import com.example.stafy_android.domain.repository.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class HistoryUiState {
    data object Loading : HistoryUiState()
    data class Success(val entries: List<TimeEntry>) : HistoryUiState()
    data object Empty : HistoryUiState()
    data class Error(val message: String) : HistoryUiState()
}

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val dashboardRepository: DashboardRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HistoryUiState>(HistoryUiState.Loading)
    val uiState: StateFlow<HistoryUiState> = _uiState.asStateFlow()

    private val _deleteError = MutableStateFlow<String?>(null)
    val deleteError: StateFlow<String?> = _deleteError.asStateFlow()

    fun loadHistory() {
        viewModelScope.launch {
            _uiState.value = HistoryUiState.Loading
            try {
                val response = dashboardRepository.getDashboard()
                if (response.isSuccessful && response.body() != null) {
                    val history = response.body()!!.history ?: emptyList()
                    if (history.isEmpty()) {
                        _uiState.value = HistoryUiState.Empty
                    } else {
                        _uiState.value = HistoryUiState.Success(history)
                    }
                } else {
                    _uiState.value = HistoryUiState.Error("Failed to load history")
                }
            } catch (e: Exception) {
                _uiState.value = HistoryUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun deleteEntry(id: Int) {
        viewModelScope.launch {
            try {
                val response = dashboardRepository.deleteTimeEntry(id)
                if (response.isSuccessful) {
                    loadHistory()
                } else {
                    _deleteError.value = "Ștergerea a eșuat"
                }
            } catch (e: Exception) {
                _deleteError.value = e.message ?: "Eroare la ștergere"
            }
        }
    }

    fun clearDeleteError() {
        _deleteError.value = null
    }
}
