package com.example.stafy_android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.stafy_android.ui.theme.LightSecondary100
import com.example.stafy_android.ui.theme.LightSecondary200
import com.example.stafy_android.ui.theme.LightSecondary400
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary900
import com.example.stafy_android.ui.theme.Primary500
import com.example.stafy_android.ui.theme.Primary600
import com.example.stafy_android.ui.theme.White
import com.example.stafy_android.ui.theme.Black40

data class DropdownOption(
    val label: String,
    val value: String
)

@Composable
fun DropdownThemed(
    options: List<DropdownOption>,
    value: String,
    onSelect: (String) -> Unit,
    placeholder: String = "Selectează o opțiune",
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
) {
    var isOpen by remember { mutableStateOf(false) }
    val selectedOption = options.find { it.value == value }
    val chevronIcon = Icons.Filled.KeyboardArrowRight

    Column(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(White, RoundedCornerShape(12.dp))
                .border(
                    width = 1.dp,
                    color = if (isOpen) Primary500 else LightSecondary200,
                    shape = RoundedCornerShape(12.dp)
                )
                .clickable { isOpen = true }
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = LightSecondary500,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                }

                Text(
                    text = selectedOption?.label ?: placeholder,
                    color = if (selectedOption != null) LightSecondary900 else LightSecondary500,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = chevronIcon,
                    contentDescription = null,
                    tint = if (isOpen) Primary500 else LightSecondary400,
                    modifier = Modifier
                        .size(20.dp)
                        .background(Color.Transparent)
                )
            }
        }
    }

    if (isOpen) {
        Dialog(
            onDismissRequest = { isOpen = false },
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
                    .background(Color(0x66000000))
                    .clickable(enabled = false) { }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Transparent)
                        .clickable { isOpen = false }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 100.dp)
                            .background(White, RoundedCornerShape(16.dp))
                    ) {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            items(options) { item ->
                                val isSelected = item.value == value
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            if (isSelected) Primary500.copy(alpha = 0.08f)
                                            else Color.Transparent
                                        )
                                        .clickable {
                                            onSelect(item.value)
                                            isOpen = false
                                        }
                                        .padding(horizontal = 16.dp, vertical = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = item.label,
                                        color = if (isSelected) Primary600 else LightSecondary900,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        fontSize = 16.sp,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isSelected) {
                                        Icon(
                                            imageVector = chevronIcon,
                                            contentDescription = null,
                                            tint = Primary500,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
