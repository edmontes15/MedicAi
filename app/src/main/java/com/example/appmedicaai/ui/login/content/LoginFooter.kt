package com.example.appmedicaai.ui.login.content

import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmedicaai.R
import com.example.appmedicaai.components.OrDivider
import com.example.appmedicaai.components.buttons.CircleIcon
import com.example.appmedicaai.components.texts.SecondaryTextLight
import com.example.appmedicaai.viewmodels.LoginViewModel

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun LoginFooter(
    configuration: Configuration,
    loginViewModel: LoginViewModel,
    context: Context
){
    val versionName = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        context.packageManager
            .getPackageInfo(context.packageName, PackageManager.PackageInfoFlags.of(0))
            .versionName
    } else {
        @Suppress("DEPRECATION")
        context.packageManager.getPackageInfo(context.packageName, 0).versionName
    }
    Column(modifier = Modifier
        .fillMaxWidth()
        .fillMaxHeight()
        .padding(start = configuration.screenWidthDp.dp/20, end = configuration.screenWidthDp.dp/20),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Spacer(modifier = Modifier.height(24.dp))
        OrDivider()
        Spacer(modifier = Modifier.height(24.dp))
        Row(modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.3f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            CircleIcon(painter = painterResource(R.drawable.icon_google), size = configuration.screenWidthDp.dp/10)
            CircleIcon(painter = painterResource(R.drawable.icon_fb), size = configuration.screenWidthDp.dp/10)
            CircleIcon(painter = painterResource(R.drawable.icon_apple), size = configuration.screenWidthDp.dp/10)
        }
        Spacer(modifier = Modifier.padding(top = configuration.screenWidthDp.dp/30))
        SecondaryTextLight(stringResource(R.string.version_name, versionName ?: "N/A"), fontSize = configuration.screenWidthDp.sp/40)
    }
}