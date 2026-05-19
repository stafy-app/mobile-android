package com.example.stafy_android.ui.components

import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stafy_android.ui.theme.LightSecondary200
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary900
import com.example.stafy_android.ui.theme.Primary500
import com.example.stafy_android.ui.theme.White
import java.util.Calendar

/**
 * Time Selector — opens the native Android TimePickerDialog (24h).
 * Compact layout so two can be placed side-by-side in a Row.
 */
@Composable
fun TimeSelector(
    label: String,
    time: String,
    onTimeSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val openPicker: () -> Unit = {
        val now = Calendar.getInstance()
        val initialHour: Int
        val initialMinute: Int
        if (time.isNotBlank() && time.contains(":")) {
            val parts = time.split(":")
            initialHour = parts.getOrNull(0)?.toIntOrNull() ?: now.get(Calendar.HOUR_OF_DAY)
            initialMinute = parts.getOrNull(1)?.toIntOrNull() ?: now.get(Calendar.MINUTE)
        } else {
            initialHour = now.get(Calendar.HOUR_OF_DAY)
            initialMinute = now.get(Calendar.MINUTE)
        }

        TimePickerDialog(
            context,
            { _, h, m -> onTimeSelected(String.format(java.util.Locale.US, "%02d:%02d", h, m)) },
            initialHour,
            initialMinute,
            true
        ).show()
    }

    Column(modifier = modifier) {
        Text(
            text = label,
            color = LightSecondary500,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .background(White, RoundedCornerShape(12.dp))
                .border(1.dp, LightSecondary200, RoundedCornerShape(12.dp))
                .clickable { openPicker() }
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.AccessTime,
                contentDescription = null,
                tint = if (time.isEmpty()) LightSecondary500 else Primary500,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = if (time.isNotEmpty()) time else "--:--",
                color = if (time.isNotEmpty()) LightSecondary900 else LightSecondary500,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
        }
    }
}