package com.example.appmedicaai.components.dialogs

import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmedicaai.R
import com.example.appmedicaai.ui.theme.ErrorColor
import com.example.appmedicaai.utils.PermissionTextProvider

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun DialogPermission(
    permissionTextProvider: PermissionTextProvider,
    isPermanentlyDeclined: Boolean,
    onDismiss: () -> Unit,
    onOkClick: () -> Unit,
    onGoToAppSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val poppinsFont = FontFamily(
        Font(R.font.poppinsbold)
    )
    AlertDialog(
        containerColor = ErrorColor,
        onDismissRequest = onDismiss,
        title = {
            Text(stringResource(id = R.string.permissionRequired), textAlign = TextAlign.Center, fontSize = configuration.screenWidthDp.sp/20, fontFamily = poppinsFont, color = Color.White)
        },
        text = {
            Column(
                modifier = Modifier.padding(top = configuration.screenWidthDp.dp/40)
            ) {
                Text(
                    text = permissionTextProvider.getDescription(
                        isPermanentlyDeclined = isPermanentlyDeclined
                    ),
                    textAlign = TextAlign.Start,
                    fontSize = configuration.screenWidthDp.sp/30,
                    color = Color.White
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (isPermanentlyDeclined) {
                    onGoToAppSettingsClick()
                } else {
                    onOkClick()
                }
                onDismiss()
            }, modifier = Modifier.border(1.dp, color = Color.White, shape = RoundedCornerShape(15.dp))) {
                Text(
                    text = if (isPermanentlyDeclined){
                        stringResource(id = R.string.grantPermission)
                    }else{
                        stringResource(id = R.string.ok)
                    }
                    , style = TextStyle(color = colorResource(
                        id = R.color.white
                    ), fontFamily = poppinsFont, fontSize = configuration.screenWidthDp.sp/35)
                )
            }
        },
        modifier = modifier
    )
}