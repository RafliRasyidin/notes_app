package com.rasyidin.notes_app.presentations.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.domain.model.ToastType
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTypography

@Composable
fun ToastComponent(
    type: ToastType,
    message: String,
    isVisible: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    val backgroundColor = when (type) {
        ToastType.Success -> NyatetColor.greenColor
        ToastType.Failed -> NyatetColor.redColor
    }
    AnimatedVisibility(
        isVisible,
        enter = slideInVertically(),
        exit = slideOutVertically()
    ) {
        Row(
            modifier = modifier
                .clip(RoundedCornerShape(20.dp))
                .clickable { onClick() }
                .background(backgroundColor)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (type) {
                    ToastType.Success -> Icons.Rounded.Check
                    ToastType.Failed -> Icons.Rounded.Close
                },
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = NyatetColor.whiteColor100
            )
            Spacer(Modifier.width(16.dp))
            Text(
                text = message,
                style = NyatetTypography.titleBanner,
                color = NyatetColor.whiteColor100
            )
        }
    }
}