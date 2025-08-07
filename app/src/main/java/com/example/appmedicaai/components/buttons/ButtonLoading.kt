package com.example.appmedicaai.components.buttons

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.appmedicaai.R
import com.example.appmedicaai.components.dialogs.DialogPermission
import com.example.appmedicaai.ui.theme.PrimaryColor
import com.example.appmedicaai.ui.theme.SecondaryColor
import com.example.appmedicaai.utils.CameraPermissionTextProvider
import com.example.appmedicaai.utils.LocationPermissionTextProvider
import com.example.appmedicaai.utils.NotifiactionPermissionTextProvider
import com.example.appmedicaai.utils.OpenSettings.openSettings
import com.example.appmedicaai.viewmodels.PermissionViewModel

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun ButtonLoadingWithPermissions(
    text: String,
    isEnabled: Boolean,
    isLoading: Boolean = false,
    fontSize: TextUnit,
    modifier: Modifier = Modifier,
    onPermissionsGranted: () -> Unit, // ✅ Acción después de permisos
    cornerRadius: Dp = 8.dp,
    buttonColor: Color = PrimaryColor,
    enabledTextColor: Color = Color.White,
    disabledTextColor: Color = Color.White,
    borderColor: Color = SecondaryColor,
    borderWidth: Dp = 2.dp,
    permissionsToRequest: Array<String> = arrayOf(
        Manifest.permission.CAMERA,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    )
) {
    val context = LocalContext.current
    val permissionViewModel: PermissionViewModel = hiltViewModel()
    val dialogQueue = permissionViewModel.visiblePermissionDialog

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { perms ->
        permissionsToRequest.forEach { permission ->
            permissionViewModel.onPermissionResult(
                permission = permission,
                isGranted = perms[permission] == true
            )
        }

        val allGranted = permissionsToRequest.all {
            ActivityCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED
        }

        if (allGranted) {
            onPermissionsGranted()
        }
    }

    ButtonLoading(
        text = text,
        isEnabled = isEnabled,
        isLoading = isLoading,
        onClick = { launcher.launch(permissionsToRequest) },
        fontSize = fontSize,
        modifier = modifier,
        buttonColor = buttonColor,
        enabledTextColor = enabledTextColor,
        disabledTextColor = disabledTextColor,
        cornerRadius = cornerRadius,
        borderColor = borderColor,
        borderWidth = borderWidth
    )

    dialogQueue.reversed().forEach { permission ->
        DialogPermission(
            permissionTextProvider = when (permission) {
                Manifest.permission.CAMERA -> CameraPermissionTextProvider()
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION -> LocationPermissionTextProvider()
                Manifest.permission.POST_NOTIFICATIONS -> NotifiactionPermissionTextProvider()
                else -> return@forEach
            },
            isPermanentlyDeclined = !shouldShowRequestPermissionRationale(context as Activity, permission),
            onDismiss = permissionViewModel::dismissDialog,
            onOkClick = {
                permissionViewModel.dismissDialog()
                launcher.launch(arrayOf(permission))
            },
            onGoToAppSettingsClick = { openSettings(context) }
        )
    }
}



@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun ButtonLoading(
    text: String,
    isEnabled: Boolean,
    isLoading: Boolean = false, // Nuevo parámetro para controlar el estado de carga
    onClick: () -> Unit,
    fontSize: TextUnit,
    modifier: Modifier = Modifier,
    buttonColor: Color = PrimaryColor,
    enabledTextColor: Color = Color.White,
    disabledTextColor: Color = Color.White, // Color del texto cuando el botón está desactivado
    cornerRadius: Dp = 2.dp,
    borderColor: Color = SecondaryColor, // Color del borde
    borderWidth: Dp = 2.dp // Grosor del borde
) {
    val poppinsFont = FontFamily(
        Font(R.font.poppinsbold)
    )
    val configuration = LocalConfiguration.current
    Button(
        enabled = isEnabled && !isLoading,
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = borderWidth,
                color = if (isEnabled) {
                    borderColor
                } else {
                    Color.White
                },
                shape = RoundedCornerShape(cornerRadius)
            )
            .height(configuration.screenWidthDp.dp / 10),
        colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
        shape = RoundedCornerShape(cornerRadius)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center) {
            if (isLoading) {
                CircularProgressIndicator()
            }else{
                Text(
                    text =text, // Cambia el texto según isLoading
                    fontFamily = poppinsFont,
                    fontSize = fontSize,
                    color = if (isEnabled) enabledTextColor else disabledTextColor
                )
            }
        }
    }
}