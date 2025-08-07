package com.example.appmedicaai.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

object OpenSettings {
    fun openSettings(context: Context){
        Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName,null)
        ).also { intent->
            context.startActivity(intent)
        }
    }
}