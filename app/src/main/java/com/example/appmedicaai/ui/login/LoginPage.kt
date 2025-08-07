package com.example.appmedicaai.ui.login

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.appmedicaai.ui.login.content.LoginBody
import com.example.appmedicaai.ui.login.content.LoginFooter
import com.example.appmedicaai.ui.login.content.LoginHead
import com.example.appmedicaai.viewmodels.LoginViewModel

@Composable
fun LoginPage(
    context: Context
){
    val configuration = LocalConfiguration.current
    val loginViewModel: LoginViewModel = hiltViewModel()
    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Column(modifier = Modifier
            .fillMaxSize()
        ){
            LoginHead(configuration)
            LoginBody(configuration,loginViewModel)
            LoginFooter(configuration,loginViewModel, context)
        }
    }
}