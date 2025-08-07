package com.example.appmedicaai.components.animations

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun CircularProgressIndicator(){
    val configuration = LocalConfiguration.current
    CircularProgressIndicator(
        color = Color.White,
        modifier = Modifier.size(configuration.screenWidthDp.dp/20)
    )
}