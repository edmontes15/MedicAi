package com.example.appmedicaai.utils

sealed class Destinations(
    val route: String
){
    data object Login: Destinations("login")
}