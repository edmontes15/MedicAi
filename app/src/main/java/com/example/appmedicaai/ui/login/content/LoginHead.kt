package com.example.appmedicaai.ui.login.content

import android.annotation.SuppressLint
import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.appmedicaai.R
import com.example.appmedicaai.components.texts.PrimaryTextBold
import com.example.appmedicaai.components.texts.SecondaryTextLight

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun LoginHead(
    configuration: Configuration
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = configuration.screenWidthDp.dp/20)
            .fillMaxHeight(0.3f)
            .background(Color.Blue),
        verticalArrangement = Arrangement.Center
    ){
        Image(painterResource(R.drawable.ic_heart), contentDescription = null)
        PrimaryTextBold("Welcome to MedicAI")
        SecondaryTextLight("Login")
    }
}