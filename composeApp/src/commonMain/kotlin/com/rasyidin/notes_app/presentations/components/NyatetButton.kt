package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTypography

@Composable
fun NyatetButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = NyatetColor.mainColor100,
            contentColor = NyatetColor.whiteColor100,
            disabledContentColor = NyatetColor.darkColor100,
            disabledContainerColor = NyatetColor.greyColor100
        )
    ) {
        Text(
            text = text,
            style = NyatetTypography.cardTitle,
            color = NyatetColor.whiteColor100
        )
    }
}

@Composable
fun NyatetButtonOutlined(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = NyatetColor.whiteColor100,
            contentColor = NyatetColor.darkColor100,
            disabledContentColor = NyatetColor.darkColor100,
            disabledContainerColor = NyatetColor.greyColor100
        ),
        border = BorderStroke(
            width = 1.dp,
            color = NyatetColor.mainColor100
        )
    ) {
        Text(
            text = text,
            style = NyatetTypography.cardTitle,
            color = NyatetColor.darkColor100
        )
    }
}