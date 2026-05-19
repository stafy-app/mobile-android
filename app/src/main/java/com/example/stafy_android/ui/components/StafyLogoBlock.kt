package com.example.stafy_android.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stafy_android.R
import com.example.stafy_android.ui.theme.Primary500

@Composable
fun StafyLogoBlock(
    width: Int = 102,
    height: Int = 102,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.stafy_logo),
            contentDescription = "Stafy Logo",
            modifier = Modifier.size(width.dp, height.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Stafy",
            color = Primary500,
            fontWeight = FontWeight.Bold,
            fontSize = 36.sp,
        )
    }
}
