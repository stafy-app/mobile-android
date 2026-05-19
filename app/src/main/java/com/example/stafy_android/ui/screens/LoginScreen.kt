package com.example.stafy_android.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stafy_android.ui.components.*
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary900

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showErrorPopup by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.Success -> onLoginSuccess()
            is AuthUiState.Error -> {
                errorMessage = (uiState as AuthUiState.Error).message
                showErrorPopup = true
                viewModel.resetState()
            }
            else -> {}
        }
    }

    SafeScreenWrapper {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            StafyLogoBlock(
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            TextInputThemed(
                value = email,
                onValueChange = { email = it },
                label = "Email",
                placeholder = "exemplu@email.com",
                icon = Icons.Filled.Email,
                keyboardType = KeyboardType.Email,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            TextInputThemed(
                value = password,
                onValueChange = { password = it },
                label = "Parola",
                placeholder = "Introdu parola",
                icon = Icons.Filled.Lock,
                isPassword = true,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            ButtonThemed(
                title = "Conectare",
                isLoading = uiState is AuthUiState.Loading,
                onClick = { viewModel.login(email, password) },
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Nu ai cont? ",
                color = LightSecondary500,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            Text(
                text = "Inregistreaza-te",
                color = LightSecondary900,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .androidClickable(onClick = onNavigateToRegister)
            )

            Spacer(modifier = Modifier.height(24.dp))

            FooterThemed(
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        PopupThemed(
            visible = showErrorPopup,
            title = "Eroare",
            message = errorMessage,
            buttonText = "OK",
            onClose = { showErrorPopup = false }
        )
    }
}
