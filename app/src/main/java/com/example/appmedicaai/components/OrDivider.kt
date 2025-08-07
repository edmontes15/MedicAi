package com.example.appmedicaai.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun OrDivider(
    modifier: Modifier = Modifier,
    text: String = "Or sign in with",
    lineColor: Color = Color(0xFFBDBDBD),
    textColor: Color = Color.Gray,
    thickness: Dp = 1.dp,
    padding: Dp = 8.dp
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Divider(
            color = lineColor,
            thickness = thickness,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = text,
            color = textColor,
            modifier = Modifier.padding(horizontal = padding),
            style = MaterialTheme.typography.bodySmall
        )
        Divider(
            color = lineColor,
            thickness = thickness,
            modifier = Modifier.weight(1f)
        )
    }
}