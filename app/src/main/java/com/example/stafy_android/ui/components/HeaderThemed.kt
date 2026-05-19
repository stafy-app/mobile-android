package com.example.stafy_android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary900
import com.example.stafy_android.ui.theme.White

@Composable
fun HeaderThemed(
    userName: String = "Utilizator",
    pageTitle: String = "",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(bottomStart = 0.dp, bottomEnd = 0.dp), clip = false)
            .background(White)
            .padding(start = 20.dp, top = 10.dp, bottom = 10.dp)
    ) {
        Text(
            text = "Bună, $userName!",
            color = LightSecondary500,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = pageTitle,
            color = LightSecondary900,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
        )
    }
}
