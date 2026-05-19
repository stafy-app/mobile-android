package com.example.stafy_android.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.stafy_android.ui.theme.White

// Status bar insets are handled by the Scaffold in MainActivity — do not add them here.
@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun SafeScreenWrapper(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(White)
    ) {
        content()
    }
}
