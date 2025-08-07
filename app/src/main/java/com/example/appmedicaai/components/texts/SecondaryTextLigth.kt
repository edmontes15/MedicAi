package com.example.appmedicaai.components.texts

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.appmedicaai.R

@Composable
fun SecondaryTextLight(
    text: String,
    fontSize: TextUnit = 16.sp,
    color: Color = Color.Black,
    maxLines: Int = 2,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Start
) {
    val poppinsFont = FontFamily(
        Font(R.font.poppinslight)
    )
    Text(
        text = text,
        style = TextStyle(
            fontSize = fontSize,
            fontFamily = poppinsFont,
            color = color,
            textAlign = textAlign
        ),
        maxLines = maxLines,
        modifier = modifier
    )
}