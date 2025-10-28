package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun MenuItemComponent(
    name: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showChevron: Boolean = false,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .background(NyatetColor.whiteColor100)
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            modifier = Modifier.size(24.dp),
            contentDescription = null,
        )
        Spacer(Modifier.width(16.dp))
        Text(
            text = name,
            modifier = Modifier.weight(1f),
            style = NyatetTypography.titleCard,
            color = NyatetColor.darkColor100
        )
        if (showChevron) {
            Spacer(Modifier.width(16.dp))
            Icon(
                imageVector = Icons.Default.ChevronRight,
                modifier = Modifier.size(24.dp),
                contentDescription = null,
                tint = NyatetColor.mainColor100
            )
        }
    }
}

@Preview(showBackground = true, name = "1. Item without Chevron")
@Composable
fun PreviewMenuItemComponentNoChevron() {
    Box(Modifier.padding(16.dp)) {
        MenuItemComponent(
            name = "About App",
            icon = Icons.Default.Info,
            onClick = {},
            showChevron = false
        )
    }
}

@Preview(showBackground = true, name = "2. Item with Chevron")
@Composable
fun PreviewMenuItemComponentWithChevron() {
    Box(Modifier.padding(16.dp)) {
        MenuItemComponent(
            name = "Settings",
            icon = Icons.Default.Settings,
            onClick = {},
            showChevron = true
        )
    }
}

@Preview(showBackground = true, name = "3. Menu List Example")
@Composable
fun PreviewMenuList() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MenuItemComponent(
            name = "Settings",
            icon = Icons.Default.Settings,
            onClick = {},
            showChevron = true
        )
        MenuItemComponent(
            name = "Rate App",
            icon = Icons.Default.Star,
            onClick = {},
            showChevron = true
        )
        MenuItemComponent(
            name = "About App",
            icon = Icons.Default.Info,
            onClick = {},
            showChevron = false
        )
    }
}