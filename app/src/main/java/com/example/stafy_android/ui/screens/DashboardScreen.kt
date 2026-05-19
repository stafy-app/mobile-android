package com.example.stafy_android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.example.stafy_android.data.remote.ActivityData
import com.example.stafy_android.ui.components.ButtonThemed
import com.example.stafy_android.ui.components.ButtonVariant
import com.example.stafy_android.ui.components.HeaderThemed
import com.example.stafy_android.ui.components.SafeScreenWrapper
import com.example.stafy_android.ui.theme.ChartCourse
import com.example.stafy_android.ui.theme.ChartDefault
import com.example.stafy_android.ui.theme.ChartDemo
import com.example.stafy_android.ui.theme.ChartMeeting
import com.example.stafy_android.ui.theme.LightSecondary300
import com.example.stafy_android.ui.theme.LightSecondary400
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary600
import com.example.stafy_android.ui.theme.LightSecondary900
import com.example.stafy_android.ui.theme.Primary300
import com.example.stafy_android.ui.theme.Primary400
import com.example.stafy_android.ui.theme.Primary500
import com.example.stafy_android.ui.theme.Rose600
import com.example.stafy_android.ui.theme.White
import java.util.Locale

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    LifecycleResumeEffect(Unit) {
        viewModel.loadDashboard()
        onPauseOrDispose {}
    }

    SafeScreenWrapper {
        Column(modifier = Modifier.fillMaxSize()) {
            HeaderThemed(
                userName = "Utilizator",
                pageTitle = "Dashboard-ul tău"
            )

            when (val state = uiState) {
                is DashboardUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Primary500)
                    }
                }

                is DashboardUiState.Success -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(vertical = 16.dp)
                    ) {
                        item {
                            InfoCard(
                                icon = Icons.Default.Schedule,
                                title = "Ore totale",
                                value = "${String.format(Locale.US, "%.1f", state.data.totalHours ?: 0.0)}h"
                            )
                        }
                        item {
                            InfoCard(
                                icon = Icons.Default.AccountBalanceWallet,
                                title = "Total încasat",
                                value = "${String.format(Locale.US, "%.2f", state.data.totalMoney ?: 0.0)} RON"
                            )
                        }

                        if (state.data.activities.isNotEmpty()) {
                            item {
                                ActivityBreakdownCard(activities = state.data.activities)
                            }
                        }

                        if (state.data.history.isNullOrEmpty() && state.data.activities.isEmpty()) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 32.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "Nu există intrări încă.\nAdaugă primul pontaj!",
                                        color = LightSecondary500,
                                        fontSize = 16.sp,
                                        textAlign = TextAlign.Center,
                                    )
                                }
                            }
                        }
                    }
                }

                is DashboardUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = state.message,
                                color = Rose600,
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            ButtonThemed(
                                title = "Reîncearcă",
                                variant = ButtonVariant.Outlined,
                                onClick = { viewModel.loadDashboard() },
                                modifier = Modifier.padding(horizontal = 40.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(White, RoundedCornerShape(12.dp))
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        androidx.compose.material3.Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Primary500,
            modifier = Modifier.size(45.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = LightSecondary500,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                color = LightSecondary900,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
            )
        }
    }
}

@Composable
private fun ActivityBreakdownCard(activities: List<ActivityData>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Repartizare Activități",
            color = LightSecondary900,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        PieChartView(activities = activities)
    }
}

@Composable
private fun PieChartView(activities: List<ActivityData>) {
    if (activities.isEmpty()) {
        Text(
            text = "Nu există date",
            color = LightSecondary500,
            fontSize = 16.sp,
            modifier = Modifier.padding(16.dp)
        )
        return
    }

    val totalHours = activities.sumOf { it.hours }

    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.foundation.Canvas(modifier = Modifier.size(160.dp)) {
                val strokeWidth = 50f
                val diameter = size.minDimension - strokeWidth
                val topLeft = androidx.compose.ui.geometry.Offset(
                    (size.width - diameter) / 2f,
                    (size.height - diameter) / 2f
                )
                val arcSize = androidx.compose.ui.geometry.Size(diameter, diameter)

                var startAngle = -90f

                activities.forEachIndexed { index, activity ->
                    val sweepAngle = ((activity.hours / totalHours) * 360).toFloat()
                    val color = getChartColorForActivity(activity.name, index)

                    drawArc(
                        color = color,
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = strokeWidth)
                    )

                    startAngle += sweepAngle
                }
            }

            Text(
                text = "100%",
                color = LightSecondary900,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        activities.forEachIndexed { index, activity ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp, horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    androidx.compose.foundation.Canvas(modifier = Modifier.size(12.dp)) {
                        drawCircle(color = getChartColorForActivity(activity.name, index))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = activity.name,
                        color = LightSecondary900,
                        fontSize = 14.sp,
                    )
                }
                Text(
                    text = "${String.format(Locale.US, "%.1f", activity.hours)}h (${String.format(Locale.US, "%.1f", activity.hours / totalHours * 100)}%)",
                    color = LightSecondary600,
                    fontSize = 14.sp,
                )
            }
        }
    }
}

private val fallbackChartColors = listOf(
    ChartDefault,
    Primary300,
    Primary400,
    LightSecondary300,
    LightSecondary400,
)

private fun getChartColorForActivity(name: String, index: Int): androidx.compose.ui.graphics.Color {
    val lowerName = name.lowercase(Locale.ROOT)
    return when {
        lowerName.contains("curs") || lowerName.contains("course") -> ChartCourse
        lowerName.contains("meet") || lowerName.contains("întâlnire") -> ChartMeeting
        lowerName.contains("demo") || lowerName.contains("demonstrație") -> ChartDemo
        else -> fallbackChartColors[index % fallbackChartColors.size]
    }
}
