package com.example.appmedicaai.ui.login.content

import android.annotation.SuppressLint
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmedicaai.R
import com.example.appmedicaai.components.buttons.ButtonLoadingWithPermissions
import com.example.appmedicaai.components.textFields.CustomTextFieldPrimary
import com.example.appmedicaai.viewmodels.LoginViewModel

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun LoginBody(
    configuration:Configuration,
    loginViewModel: LoginViewModel
){
    val email by loginViewModel.email.collectAsState()
    val password by loginViewModel.password.collectAsState()
    val loadingProgress by loginViewModel.loading.collectAsState()

    Column(modifier = Modifier
        .padding(
            start = configuration.screenWidthDp.dp/20,
            end = configuration.screenWidthDp.dp/20
        )
        .fillMaxWidth()
        .fillMaxHeight(0.6f),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        CustomTextFieldPrimary(
            label = stringResource(id = R.string.email),
            text = email,
            onTextChange = loginViewModel::onEmailChange,
            fontSize = configuration.screenWidthDp.sp/35,
            isPassword = false,
            keyboardType = KeyboardType.Email,
            modifier = Modifier
                .padding(bottom = 16.dp)
                .height(configuration.screenWidthDp.dp / 8))
        Spacer(modifier = Modifier.padding(top = configuration.screenWidthDp.dp/20))
        CustomTextFieldPrimary(
            label = stringResource(id = R.string.password),
            text = password,
            onTextChange = loginViewModel::onPasswordChange,
            fontSize = configuration.screenWidthDp.sp/35,
            isPassword = true,
            keyboardType = KeyboardType.Password,
            modifier = Modifier
                .padding(bottom = 16.dp)
                .height(configuration.screenWidthDp.dp / 8))
        Spacer(modifier = Modifier.padding(bottom = configuration.screenWidthDp.dp/8))
        ButtonLoadingWithPermissions(
            text = stringResource(id = R.string.login),
            isEnabled = email.isNotEmpty() && password.isNotEmpty(),
            isLoading = loadingProgress,
            fontSize = configuration.screenWidthDp.sp / 32,
            modifier = Modifier.height(configuration.screenWidthDp.dp / 7),
            onPermissionsGranted = {

            }
        )


    }
}