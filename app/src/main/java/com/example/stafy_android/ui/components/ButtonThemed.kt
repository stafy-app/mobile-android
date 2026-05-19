package com.example.stafy_android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stafy_android.ui.theme.LightSecondary200
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.Primary500
import com.example.stafy_android.ui.theme.Primary500_30
import com.example.stafy_android.ui.theme.White
import com.example.stafy_android.ui.theme.Rose600

@Composable
fun ButtonThemed(
    title: String = "Button",
    variant: ButtonVariant = ButtonVariant.Primary,
    heightDp: Int = 56,
    isLoading: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isPrimary = variant == ButtonVariant.Primary
    val isDestructive = variant == ButtonVariant.Destructive

    val bgColor = when {
        isLoading -> if (isPrimary) Primary500.copy(alpha = 0.5f) else White.copy(alpha = 0.5f)
        isDestructive -> Rose600
        isPrimary -> Primary500
        else -> Color.Transparent
    }
    val textColor = when {
        isDestructive -> White
        isPrimary -> White
        else -> LightSecondary500
    }
    val borderModifier = if (!isPrimary && !isDestructive) {
        Modifier.border(width = 2.dp, color = LightSecondary200, shape = RoundedCornerShape(12.dp))
    } else {
        Modifier
    }

    val shape = RoundedCornerShape(12.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp)
            .then(
                if (isPrimary && !isLoading) {
                    Modifier.shadow(
                        elevation = 4.dp,
                        shape = shape,
                        ambientColor = Primary500_30,
                        spotColor = Primary500_30
                    )
                } else Modifier
            )
            .then(borderModifier)
            .clip(shape)
            .background(bgColor, shape)
            .androidClickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = textColor,
                strokeWidth = 2.dp,
            )
        } else {
            Text(
                text = title,
                color = textColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
            )
        }
    }
}

enum class ButtonVariant {
    Primary,
    Outlined,
    Destructive
}
