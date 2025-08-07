package com.example.appmedicaai.components.textFields

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import com.example.appmedicaai.R
import com.example.appmedicaai.components.texts.PrimaryTextBold
import com.example.appmedicaai.ui.theme.TextFieldColor

@Composable
fun CustomTextFieldPrimary(
    label: String,
    text: String,
    onTextChange: (String) -> Unit,
    fontSize: TextUnit,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    modifier: Modifier = Modifier,
    colorBackground: Color = TextFieldColor,
    borderColor: Color = Color.Transparent,
    texPlaceHolder: String = "",
    borderWith: Float = 0.0f,
    textColor: Color = Color.Black
) {
    var hidden by remember { mutableStateOf(isPassword) }
    var textFieldSize by remember { mutableStateOf(Size.Zero) }
    Column(horizontalAlignment = Alignment.Start){
        PrimaryTextBold(
            text = label,
            fontSize = fontSize,
            borderColor = borderColor,
            borderWith = borderWith,
            color = textColor
        )

        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            maxLines = 1,
            singleLine = true,
            textStyle = TextStyle(fontSize = fontSize, color = Color.Black),
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = keyboardType,
                imeAction = if (isPassword) ImeAction.Done else ImeAction.Next
            ),
            visualTransformation =
                if (isPassword && hidden) PasswordVisualTransformation() else VisualTransformation.None,
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { hidden = !hidden }) {
                        val vector = painterResource(
                            if (hidden) R.drawable.ic_visibility
                            else R.drawable.ic_visibility_off
                        )
                        val description = if (hidden) "Ocultar contraseña" else "Revelar contraseña"
                        Icon(painter = vector, contentDescription = description)
                    }
                }
            } else null,
            modifier = modifier
                .clip(RoundedCornerShape(10.dp))
                .background(colorResource(id = R.color.black))
                .fillMaxWidth()
                .onGloballyPositioned { coordinates ->
                    textFieldSize = coordinates.size.toSize()
                }
                .height(56.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = borderColor,
                unfocusedBorderColor = borderColor.copy(alpha = 0.3f),
                disabledBorderColor = borderColor.copy(alpha = 0.1f),
                focusedContainerColor = colorBackground,
                unfocusedContainerColor = colorBackground,
                disabledContainerColor = colorBackground
            ),
            shape = RoundedCornerShape(10.dp),
            placeholder = { Text(texPlaceHolder, fontSize = 16.sp, color = Color.Gray) }
        )
    }
}