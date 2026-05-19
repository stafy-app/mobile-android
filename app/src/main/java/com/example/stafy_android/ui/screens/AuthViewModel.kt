package com.example.stafy_android.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.stafy_android.data.remote.RegisterRequest
import com.example.stafy_android.domain.repository.AuthRepository
import com.example.stafy_android.util.TokenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(email: String, parolan: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                val response = authRepository.login(username = email, password = parolan)
                if (response.isSuccessful && response.body()?.accessToken != null) {
                    tokenManager.saveToken(response.body()?.accessToken!!)
                    _uiState.value = AuthUiState.Success
                } else {
                    _uiState.value = AuthUiState.Error(response.body()?.error ?: "Login failed")
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun register(
        nume: String,
        prenume: String,
        email: String,
        telefon: String,
        rol: String,
        parolan: String
    ) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                // RN maps "Nume" → first_name and "Prenume" → last_name; phone is not sent.
                val response = authRepository.register(
                    RegisterRequest(
                        firstName = nume,
                        lastName = prenume,
                        email = email,
                        role = rol,
                        password = parolan,
                    )
                )
                if (response.isSuccessful) {
                    _uiState.value = AuthUiState.RegisterSuccess
                } else {
                    _uiState.value = AuthUiState.Error(response.body()?.error ?: "Registration failed")
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}

sealed class AuthUiState {
    data object Idle : AuthUiState()
    data object Loading : AuthUiState()
    data object Success : AuthUiState()
    data object RegisterSuccess : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}
