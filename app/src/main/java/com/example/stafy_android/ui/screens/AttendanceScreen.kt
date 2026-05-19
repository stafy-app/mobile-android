package com.example.stafy_android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.example.stafy_android.data.remote.ActivityRate
import com.example.stafy_android.data.remote.TimeEntryRequest
import com.example.stafy_android.ui.components.*
import com.example.stafy_android.ui.theme.LightSecondary200
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary50
import com.example.stafy_android.ui.theme.LightSecondary600
import com.example.stafy_android.ui.theme.LightSecondary900
import com.example.stafy_android.ui.theme.Primary500
import com.example.stafy_android.ui.theme.Rose600
import com.example.stafy_android.ui.theme.White
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun AttendanceScreen(
    viewModel: AttendanceViewModel = hiltViewModel(),
    onSaveSuccess: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val activities by viewModel.activities.collectAsState()

    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var selectedActivityId by remember { mutableStateOf<Int?>(null) }
    var startTime by remember { mutableStateOf("") }
    var stopTime by remember { mutableStateOf("") }

    var showPopup by remember { mutableStateOf(false) }
    var popupTitle by remember { mutableStateOf("") }
    var popupMessage by remember { mutableStateOf("") }

    LifecycleResumeEffect(Unit) {
        viewModel.loadActivities()
        onPauseOrDispose {}
    }

    val selectedActivity = remember(selectedActivityId, activities) {
        activities.find { it.id == selectedActivityId }
    }

    val calculatedHours = remember(startTime, stopTime) {
        if (startTime.isNotBlank() && stopTime.isNotBlank()) {
            try {
                val partsStart = startTime.split(":")
                val partsStop = stopTime.split(":")
                val startMinutes = partsStart[0].toInt() * 60 + partsStart[1].toInt()
                val stopMinutes = partsStop[0].toInt() * 60 + partsStop[1].toInt()
                val diff = stopMinutes - startMinutes
                if (diff > 0) diff / 60.0 else 0.0
            } catch (e: Exception) {
                0.0
            }
        } else 0.0
    }

    val rateValue = selectedActivity?.rate ?: 0.0
    val totalEarnings = calculatedHours * rateValue

    LaunchedEffect(uiState) {
        when (uiState) {
            is AttendanceUiState.Success -> {
                popupTitle = "Succes"
                popupMessage = "Pontajul a fost salvat cu succes!"
                showPopup = true
                viewModel.resetState()
            }
            is AttendanceUiState.Error -> {
                popupTitle = "Eroare"
                popupMessage = (uiState as AttendanceUiState.Error).message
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
                .verticalScroll(rememberScrollState())
        ) {
            HeaderThemed(
                userName = "Utilizator",
                pageTitle = "Adaugă-ți Pontajul"
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                CalendarThemed(
                    selectedDate = selectedDate,
                    onDateSelected = { selectedDate = it }
                )

                Spacer(modifier = Modifier.height(24.dp))

                ActivityChips(
                    activities = activities,
                    selectedId = selectedActivityId,
                    onSelect = { selectedActivityId = it.id }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TimeSelector(
                        label = "ORA START",
                        time = startTime,
                        onTimeSelected = { startTime = it },
                        modifier = Modifier.weight(1f)
                    )
                    TimeSelector(
                        label = "ORA STOP",
                        time = stopTime,
                        onTimeSelected = { stopTime = it },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                if (calculatedHours > 0) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(LightSecondary50, RoundedCornerShape(12.dp))
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "Rezumat Calculat",
                            color = LightSecondary900,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Ore lucrate:",
                                color = LightSecondary600,
                                fontSize = 16.sp,
                            )
                            Text(
                                text = "${String.format(Locale.US, "%.2f", calculatedHours)}h",
                                color = LightSecondary900,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                            )
                        }

                        if (rateValue > 0) {
                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Rată orară:",
                                    color = LightSecondary600,
                                    fontSize = 16.sp,
                                )
                                Text(
                                    text = "${String.format(Locale.US, "%.2f", rateValue)} RON/h",
                                    color = LightSecondary900,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            HorizontalDivider(color = LightSecondary500.copy(alpha = 0.2f))
                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Total câștig:",
                                    color = Primary500,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                )
                                Text(
                                    text = "${String.format(Locale.US, "%.2f", totalEarnings)} RON",
                                    color = Primary500,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }

                ButtonThemed(
                    title = "Salvează",
                    isLoading = uiState is AttendanceUiState.Loading,
                    onClick = {
                        if (selectedActivity != null && startTime.isNotEmpty()
                            && stopTime.isNotEmpty()
                        ) {
                            val dateStr = selectedDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                            val timeStartISO = "${dateStr}T${startTime}:00"
                            val timeEndISO = "${dateStr}T${stopTime}:00"
                            viewModel.saveTimeEntry(
                                TimeEntryRequest(
                                    timeStart = timeStartISO,
                                    timeEnd = timeEndISO,
                                    activity = selectedActivity!!.activityName
                                )
                            )
                        }
                    },
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                if (selectedActivityId == null && startTime.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Te rog selectează o activitate",
                        color = Rose600,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }
                if (calculatedHours == 0.0 && startTime.isNotEmpty() && stopTime.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Ora de sfârșit trebuie să fie după ora de început",
                        color = Rose600,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }
            }
        }

        PopupThemed(
            visible = showPopup,
            title = popupTitle,
            message = popupMessage,
            buttonText = "OK",
            onClose = {
                showPopup = false
                if (uiState is AttendanceUiState.Success) {
                    onSaveSuccess()
                }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ActivityChips(
    activities: List<ActivityRate>,
    selectedId: Int?,
    onSelect: (ActivityRate) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Tip activitate",
            color = LightSecondary500,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        if (activities.isEmpty()) {
            Text(
                text = "Nu ai adăugat activități. Adaugă din Profil.",
                color = LightSecondary500,
                fontSize = 14.sp,
            )
            return@Column
        }

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            activities.forEach { activity ->
                val isSelected = activity.id == selectedId
                Box(
                    modifier = Modifier
                        .background(
                            color = if (isSelected) Primary500 else White,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = if (isSelected) Primary500 else LightSecondary200,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable { onSelect(activity) }
                        .padding(horizontal = 18.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = activity.activityName,
                        color = if (isSelected) White else LightSecondary500,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        fontSize = 14.sp,
                    )
                }
            }
        }
    }
}

@Composable
private fun HorizontalDivider(color: androidx.compose.ui.graphics.Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(color)
    )
}