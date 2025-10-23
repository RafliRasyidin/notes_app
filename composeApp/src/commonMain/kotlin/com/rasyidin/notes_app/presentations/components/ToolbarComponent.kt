package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_arrow_left
import org.jetbrains.compose.resources.vectorResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ToolbarComponent(
    modifier: Modifier = Modifier,
    showNavigationIcon: Boolean = false,
    title: String = "",
    menus: List<MenuToolbarUi> = emptyList(),
    onNavBackClick: () -> Unit = {},
    onMenuClick: (MenuToolbarUi) -> Unit = {}
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showNavigationIcon) {
            Icon(
                imageVector = vectorResource(Res.drawable.ic_arrow_left),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .clickable { onNavBackClick() }
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = title,
            style = NyatetTypography.titleBold01,
            color = NyatetColor.darkColor100,
            modifier = Modifier
                .weight(1F)
                .padding(end = if (menus.isNotEmpty()) 16.dp else 0.dp),
            maxLines = 1
        )
        if (menus.isNotEmpty()) {
            menus.forEachIndexed { index, menu ->
                val isLastItem = index == menus.lastIndex
                if (menu.showBackgroundIcon) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(NyatetColor.whiteColor100)
                            .clickable { onMenuClick(menu) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = vectorResource(menu.icon),
                            contentDescription = null,
                            modifier = Modifier.padding(11.dp),
                            tint = NyatetColor.darkColor100
                        )
                    }
                } else {
                    Icon(
                        imageVector = vectorResource(menu.icon),
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape)
                            .clickable { onMenuClick(menu) },
                        tint = NyatetColor.darkColor100
                    )
                }

                if (!isLastItem) {
                    Spacer(Modifier.width(20.dp))
                }
            }
        }
    }
}


@Preview(showBackground = true, name = "1. Title Only")
@Composable
fun PreviewToolbarTitleOnly() {
    ToolbarComponent(title = "Notes")
}

@Preview(showBackground = true, name = "2. Navigation Only")
@Composable
fun PreviewToolbarNavOnly() {
    ToolbarComponent(showNavigationIcon = true)
}

@Preview(showBackground = true, name = "3. Nav and Title")
@Composable
fun PreviewToolbarNavAndTitle() {
    ToolbarComponent(
        showNavigationIcon = true,
        title = "Profile"
    )
}

@Preview(showBackground = true, name = "4. Title and Menus")
@Composable
fun PreviewToolbarTitleAndMenus() {
    ToolbarComponent(
        title = "Home",
        menus = listOf(
            MenuToolbarUi(icon = Res.drawable.ic_arrow_left, showBackgroundIcon = true),
            MenuToolbarUi(icon = Res.drawable.ic_arrow_left)
        )
    )
}

@Preview(showBackground = true, name = "5. Menus Only")
@Composable
fun PreviewToolbarMenusOnly() {
    ToolbarComponent(
        menus = listOf(
            MenuToolbarUi(icon = Res.drawable.ic_arrow_left)
        )
    )
}


@Preview(showBackground = true, name = "6. All Elements (Long Title)")
@Composable
fun PreviewToolbarAllElements() {
    ToolbarComponent(
        showNavigationIcon = true,
        title = "A Very Long Title to Check Ellipsis",
        menus = listOf(
            MenuToolbarUi(icon = Res.drawable.ic_arrow_left, showBackgroundIcon = true),
            MenuToolbarUi(icon = Res.drawable.ic_arrow_left)
        )
    )
}

@Preview(showBackground = true, name = "7. Default (Empty)")
@Composable
fun PreviewToolbarDefault() {
    ToolbarComponent()
}