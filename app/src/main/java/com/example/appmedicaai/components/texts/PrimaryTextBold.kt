package com.example.appmedicaai.components.texts

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import  com.example.appmedicaai.R

@Composable
fun PrimaryTextBold(
    text: String,
    fontSize: TextUnit = 16.sp,
    color: Color = Color.Black,
    modifier: Modifier = Modifier,
    borderColor: Color = Color.Transparent,
    borderWith: Float = 0.0f,
    textAlign: TextAlign = TextAlign.Start
) {
    val poppinsFont = FontFamily(
        Font(R.font.poppinsbold)
    )
    Box(modifier = modifier) {
        Text(
            text = text,
            style = TextStyle(
                fontSize = fontSize,
                fontFamily = poppinsFont,
                drawStyle = Stroke(width = borderWith),
                color = borderColor
            )
        )
        Text(
            text = text,
            style = TextStyle(
                fontSize = fontSize,
                fontFamily = poppinsFont,
                color = color,
                textAlign = textAlign
            )
        )
    }
}