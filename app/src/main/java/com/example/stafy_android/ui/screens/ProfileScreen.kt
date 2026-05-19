package com.example.stafy_android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.example.stafy_android.data.remote.ActivityRate
import com.example.stafy_android.ui.components.*
import com.example.stafy_android.ui.theme.*

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = hiltViewModel(),
    onLogout: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val rates by viewModel.rates.collectAsState()
    val actionError by viewModel.actionError.collectAsState()

    var showAddRatePopup by remember { mutableStateOf(false) }
    var rateToEdit by remember { mutableStateOf<ActivityRate?>(null) }
    var rateToDelete by remember { mutableStateOf<ActivityRate?>(null) }

    LifecycleResumeEffect(Unit) {
        viewModel.loadProfile()
        viewModel.loadRates()
        onPauseOrDispose {}
    }

    SafeScreenWrapper {
        Column(modifier = Modifier.fillMaxSize()) {
            HeaderThemed(
                userName = "Utilizator",
                pageTitle = "Profilul tău"
            )

            when (val state = uiState) {
                is ProfileUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Primary500)
                    }
                }

                is ProfileUiState.Success -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(24.dp))

                        val firstName = state.user.firstName ?: ""
                        val lastName = state.user.lastName ?: ""
                        val initials = "${firstName.firstOrNull() ?: 'U'}${lastName.firstOrNull() ?: 'S'}".uppercase()

                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .background(Primary100, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initials,
                                color = Primary700,
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp,
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "$firstName $lastName",
                            color = LightSecondary900,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        state.user.role?.let { role ->
                            Box(
                                modifier = Modifier
                                    .background(Primary100, RoundedCornerShape(20.dp))
                                    .padding(horizontal = 16.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = role.replaceFirstChar { it.uppercase() },
                                    color = Primary700,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp,
                                )
                            }
                        }

                        state.user.email?.let { email ->
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = email,
                                color = LightSecondary500,
                                fontSize = 14.sp,
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        TipCardsGrid()

                        Spacer(modifier = Modifier.height(24.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Tarifele tale",
                                color = LightSecondary900,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                            )
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Primary500, CircleShape)
                                    .androidClickable { showAddRatePopup = true },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Adaugă tarif",
                                    tint = White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        if (rates.isEmpty()) {
                            Text(
                                text = "Nu ai adăugat niciun tarif încă.",
                                color = LightSecondary500,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                rates.forEach { rate ->
                                    HourlyRateCard(
                                        rate = rate,
                                        onClick = { rateToEdit = rate },
                                        onLongPress = { rateToDelete = rate }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        ButtonThemed(
                            title = "Deconectare",
                            onClick = onLogout
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        FooterThemed()
                    }
                }

                is ProfileUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = state.message,
                                color = Rose600,
                                fontSize = 16.sp,
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            ButtonThemed(
                                title = "Reîncearcă",
                                variant = ButtonVariant.Outlined,
                                onClick = { viewModel.loadProfile() },
                                modifier = Modifier.padding(horizontal = 40.dp)
                            )
                        }
                    }
                }
            }
        }

        if (showAddRatePopup) {
            RatePopup(
                title = "Adaugă tarif",
                initialName = "",
                initialRate = "",
                showNameField = true,
                onCancel = { showAddRatePopup = false },
                onConfirm = { name, rate ->
                    viewModel.addRate(name, rate)
                    showAddRatePopup = false
                }
            )
        }

        rateToEdit?.let { rate ->
            RatePopup(
                title = "Editează ${rate.activityName}",
                initialName = rate.activityName,
                initialRate = rate.rate.toString(),
                showNameField = false,
                onCancel = { rateToEdit = null },
                onConfirm = { _, newRate ->
                    rate.id?.let { viewModel.updateRate(it, newRate) }
                    rateToEdit = null
                }
            )
        }

        DeletePopupThemed(
            visible = rateToDelete != null,
            title = "Șterge tariful?",
            message = "Această acțiune este definitivă și nu poate fi anulată.",
            onCancel = { rateToDelete = null },
            onConfirm = {
                rateToDelete?.id?.let { viewModel.deleteRate(it) }
                rateToDelete = null
            }
        )

        PopupThemed(
            visible = actionError != null,
            title = "Eroare",
            message = actionError ?: "",
            onClose = { viewModel.clearError() }
        )
    }
}

@Composable
private fun TipCardsGrid() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TipCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Schedule,
                iconColor = Primary500,
                bgColor = TipOrangeBg,
                title = "Pontaj Precis",
                description = "Urmărește-ți orele lucrate cu acuratețe."
            )
            TipCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Category,
                iconColor = Color(0xFF2563EB), // blue-600
                bgColor = TipBlueBg,
                title = "Grupare Activități",
                description = "Organizează activitățile pe categorii."
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TipCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Notifications,
                iconColor = Color(0xFF4F46E5), // indigo-600
                bgColor = TipIndigoBg,
                title = "Notificări",
                description = "Primește amintiri pentru pontaj."
            )
            TipCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.AttachMoney,
                iconColor = Success,
                bgColor = TipGreenBg,
                title = "Venit Brut",
                description = "Calculează salariul brut automat."
            )
        }
    }
}

@Composable
private fun TipCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    iconColor: Color,
    bgColor: Color,
    title: String,
    description: String
) {
    Column(
        modifier = modifier
            .background(bgColor, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = title,
            color = LightSecondary900,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = description,
            color = LightSecondary600,
            fontSize = 11.sp,
        )
    }
}

@Composable
private fun HourlyRateCard(
    rate: ActivityRate,
    onClick: () -> Unit,
    onLongPress: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, RoundedCornerShape(12.dp))
            .androidLongPressable(onLongPress = onLongPress, onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = rate.activityName,
            color = LightSecondary900,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
        )
        Text(
            text = "${String.format(java.util.Locale.US, "%.2f", rate.rate)} RON/h",
            color = Primary500,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
        )
    }
}

@Composable
private fun RatePopup(
    title: String,
    initialName: String,
    initialRate: String,
    showNameField: Boolean,
    onCancel: () -> Unit,
    onConfirm: (name: String, rate: Double) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var rateText by remember { mutableStateOf(initialRate) }
    var error by remember { mutableStateOf<String?>(null) }

    Dialog(
        onDismissRequest = onCancel,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .background(LightSecondary50, RoundedCornerShape(16.dp))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = LightSecondary900,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                if (showNameField) {
                    TextInputThemed(
                        value = name,
                        onValueChange = { name = it },
                        label = "Activitate",
                        placeholder = "ex: Programare"
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                TextInputThemed(
                    value = rateText,
                    onValueChange = { rateText = it.filter { ch -> ch.isDigit() || ch == '.' } },
                    label = "Tarif (RON/h)",
                    placeholder = "ex: 50",
                    keyboardType = KeyboardType.Number
                )

                error?.let {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = it,
                        color = Rose600,
                        fontSize = 13.sp,
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .background(LightSecondary200, RoundedCornerShape(12.dp))
                            .androidClickable(onClick = onCancel),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Anulare",
                            color = LightSecondary800,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .background(Primary500, RoundedCornerShape(12.dp))
                            .androidClickable {
                                val rateValue = rateText.toDoubleOrNull()
                                when {
                                    showNameField && name.isBlank() -> {
                                        error = "Introdu numele activității"
                                    }
                                    rateValue == null || rateValue <= 0 -> {
                                        error = "Introdu un tarif valid"
                                    }
                                    else -> {
                                        error = null
                                        onConfirm(name.trim(), rateValue)
                                    }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Salvează",
                            color = White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                        )
                    }
                }
            }
        }
    }
}

