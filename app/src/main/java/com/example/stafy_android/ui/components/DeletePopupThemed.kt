package com.example.stafy_android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.stafy_android.ui.theme.Black50
import com.example.stafy_android.ui.theme.LightSecondary200
import com.example.stafy_android.ui.theme.LightSecondary50
import com.example.stafy_android.ui.theme.LightSecondary600
import com.example.stafy_android.ui.theme.LightSecondary800
import com.example.stafy_android.ui.theme.LightSecondary900
import com.example.stafy_android.ui.theme.Rose600
import com.example.stafy_android.ui.theme.White

@Composable
fun DeletePopupThemed(
    visible: Boolean,
    title: String = "Ești sigur?",
    message: String = "Această acțiune este definitivă și nu poate fi anulată.",
    cancelText: String = "Anulare",
    confirmText: String = "Șterge",
    onCancel: () -> Unit,
    onConfirm: () -> Unit
) {
    if (visible) {
        Dialog(
            onDismissRequest = onCancel,
            properties = DialogProperties(
                dismissOnBackPress = true,
                dismissOnClickOutside = true,
                usePlatformDefaultWidth = false
            )
        ) {
            androidx.compose.foundation.layout.Box(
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
                        fontSize = 24.sp,
                        color = LightSecondary900,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = message,
                        fontSize = 16.sp,
                        color = LightSecondary600,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    Row(modifier = Modifier.fillMaxWidth()) {
                        androidx.compose.foundation.layout.Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                                .background(LightSecondary200, RoundedCornerShape(12.dp))
                                .androidClickable(onClick = onCancel)
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = cancelText,
                                color = LightSecondary800,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                            )
                        }

                        Spacer(modifier = Modifier.padding(horizontal = 6.dp))

                        androidx.compose.foundation.layout.Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                                .background(Rose600, RoundedCornerShape(12.dp))
                                .androidClickable(onClick = onConfirm)
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = confirmText,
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
}
