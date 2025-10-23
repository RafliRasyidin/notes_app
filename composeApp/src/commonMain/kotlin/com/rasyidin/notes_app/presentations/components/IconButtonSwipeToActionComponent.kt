package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.presentations.themes.NyatetColor

@Composable
fun IconButtonSwipeToActionComponent(
    alignment: Alignment,
    icon: ImageVector,
    tintIcon: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(alignment)
    ) {
        Box(
            modifier = Modifier
                .padding(start = 16.dp)
                .clip(RoundedCornerShape((12.dp)))
                .background(NyatetColor.whiteColor100)
                .wrapContentSize(alignment),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .padding(12.dp)
                    .size(26.dp),
                tint = tintIcon
            )
        }
    }
}