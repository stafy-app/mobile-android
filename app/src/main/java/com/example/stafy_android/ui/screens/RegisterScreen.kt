package com.example.stafy_android.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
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
fun RegisterScreen(
    viewModel: AuthViewModel,
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var nume by remember { mutableStateOf("") }
    var prenume by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefon by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("") }
    var parolan by remember { mutableStateOf("") }
    var showPopup by remember { mutableStateOf(false) }
    var popupTitle by remember { mutableStateOf("") }
    var popupMessage by remember { mutableStateOf("") }
    var isSuccessPopup by remember { mutableStateOf(false) }

    val rolOptions = listOf(
        DropdownOption("Angajat", "employee"),
        DropdownOption("Manager", "manager")
    )

    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.RegisterSuccess -> {
                popupTitle = "Cont creat"
                popupMessage = "Contul tău a fost creat cu succes! Verifică emailul pentru confirmare."
                isSuccessPopup = true
                showPopup = true
                viewModel.resetState()
            }
            is AuthUiState.Error -> {
                popupTitle = "Eroare"
                popupMessage = (uiState as AuthUiState.Error).message
                isSuccessPopup = false
                showPopup = true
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
            Spacer(modifier = Modifier.height(40.dp))

            StafyLogoBlock(
                modifier = Modifier.padding(bottom = 20.dp)
            )

            Text(
                text = "Creeaza cont",
                color = LightSecondary900,
                fontWeight = FontWeight.Bold,
                fontSize = 36.sp,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Creeaza cont și începe să îți organizezi timpul",
                color = LightSecondary500,
                fontWeight = FontWeight.Light,
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            TextInputThemed(
                value = nume,
                onValueChange = { nume = it },
                label = "Nume",
                placeholder = "Introdu numele de familie",
                icon = Icons.Filled.Person,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            TextInputThemed(
                value = prenume,
                onValueChange = { prenume = it },
                label = "Prenume",
                placeholder = "Introdu prenumele",
                icon = Icons.Filled.Person,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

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
                value = telefon,
                onValueChange = { telefon = it },
                label = "Telefon",
                placeholder = "07XXXXXXXX",
                icon = Icons.Filled.Phone,
                keyboardType = KeyboardType.Phone,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            DropdownThemed(
                options = rolOptions,
                value = rol,
                onSelect = { rol = it },
                placeholder = "Selectează un rol",
                icon = Icons.Filled.Person,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            TextInputThemed(
                value = parolan,
                onValueChange = { parolan = it },
                label = "Parola",
                placeholder = "Introdu parola",
                icon = Icons.Filled.Lock,
                isPassword = true,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            ButtonThemed(
                title = "Creează cont",
                isLoading = uiState is AuthUiState.Loading,
                onClick = { viewModel.register(nume, prenume, email, telefon, rol, parolan) },
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = "Ai deja cont? ",
                color = LightSecondary500,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "Conecteaza-te",
                color = LightSecondary900,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.androidClickable(onClick = onNavigateToLogin)
            )

            Spacer(modifier = Modifier.height(24.dp))

            FooterThemed(
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        PopupThemed(
            visible = showPopup,
            title = popupTitle,
            message = popupMessage,
            buttonText = "OK",
            onClose = {
                showPopup = false
                if (isSuccessPopup) {
                    onRegisterSuccess()
                }
            }
        )
    }
}
