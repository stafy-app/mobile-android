package com.example.stafy_android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.example.stafy_android.data.remote.TimeEntry
import com.example.stafy_android.ui.components.ButtonThemed
import com.example.stafy_android.ui.components.ButtonVariant
import com.example.stafy_android.ui.components.DeletePopupThemed
import com.example.stafy_android.ui.components.HeaderThemed
import com.example.stafy_android.ui.components.PopupThemed
import com.example.stafy_android.ui.components.SafeScreenWrapper
import com.example.stafy_android.ui.components.androidLongPressable
import com.example.stafy_android.ui.theme.LightSecondary100
import com.example.stafy_android.ui.theme.LightSecondary400
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary50
import com.example.stafy_android.ui.theme.LightSecondary900
import com.example.stafy_android.ui.theme.Primary500
import com.example.stafy_android.ui.theme.White

@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val deleteError by viewModel.deleteError.collectAsState()

    var entryToDelete by remember { mutableStateOf<TimeEntry?>(null) }

    LifecycleResumeEffect(Unit) {
        viewModel.loadHistory()
        onPauseOrDispose {}
    }

    SafeScreenWrapper {
        Column(modifier = Modifier.fillMaxSize()) {
            HeaderThemed(
                userName = "Utilizator",
                pageTitle = "Istoricul tau"
            )

            when (val state = uiState) {
                is HistoryUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Primary500)
                    }
                }

                is HistoryUiState.Success -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(20.dp)
                    ) {
                        HistoryTable(
                            entries = state.entries,
                            onLongPress = { entry ->
                                if (entry.id != null) entryToDelete = entry
                            }
                        )
                    }
                }

                is HistoryUiState.Empty -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Nu există pontaje înregistrate.",
                            color = LightSecondary500,
                            fontSize = 16.sp,
                        )
                    }
                }

                is HistoryUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = state.message,
                                color = com.example.stafy_android.ui.theme.Rose600,
                                fontSize = 16.sp,
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            ButtonThemed(
                                title = "Reîncearcă",
                                variant = ButtonVariant.Outlined,
                                onClick = { viewModel.loadHistory() },
                                modifier = Modifier.padding(horizontal = 40.dp)
                            )
                        }
                    }
                }
            }
        }

        DeletePopupThemed(
            visible = entryToDelete != null,
            title = "Șterge pontajul?",
            message = "Această acțiune este definitivă și nu poate fi anulată.",
            onCancel = { entryToDelete = null },
            onConfirm = {
                entryToDelete?.id?.let { viewModel.deleteEntry(it) }
                entryToDelete = null
            }
        )

        PopupThemed(
            visible = deleteError != null,
            title = "Eroare",
            message = deleteError ?: "",
            onClose = { viewModel.clearDeleteError() }
        )
    }
}

@Composable
private fun HistoryTable(
    entries: List<TimeEntry>,
    onLongPress: (TimeEntry) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, RoundedCornerShape(16.dp))
            .border(1.dp, LightSecondary100, RoundedCornerShape(16.dp))
    ) {
        Text(
            text = "Ultimele intrări",
            color = LightSecondary900,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(LightSecondary50)
                .border(width = 1.dp, color = LightSecondary100)
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TableHeaderCell("ACTIVITATE", weight = 1.5f, align = TextAlign.Start)
            TableHeaderCell("DATA", weight = 1f, align = TextAlign.Start)
            TableHeaderCell("DURATĂ", weight = 1f, align = TextAlign.Center)
            TableHeaderCell("TARIF", weight = 1f, align = TextAlign.End)
        }

        entries.forEachIndexed { index, entry ->
            val isLast = index == entries.lastIndex
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (entry.id != null) Modifier.androidLongPressable(onLongPress = { onLongPress(entry) })
                        else Modifier
                    )
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = entry.activityName,
                    color = LightSecondary900,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1.5f)
                )
                Text(
                    text = entry.date,
                    color = LightSecondary500,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${String.format(java.util.Locale.US, "%.2f", entry.hours)}h",
                    color = LightSecondary900,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${entry.rate.toInt()} lei",
                    color = LightSecondary900,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    textAlign = TextAlign.End,
                    modifier = Modifier.weight(1f)
                )
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(LightSecondary50)
                )
            }
        }
    }
}

@Composable
private fun RowScope.TableHeaderCell(
    text: String,
    weight: Float,
    align: TextAlign
) {
    Text(
        text = text,
        color = LightSecondary400,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        letterSpacing = 0.5.sp,
        textAlign = align,
        modifier = Modifier.weight(weight)
    )
}