package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.domain.model.MenuNavBarUi
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTheme
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_add_outlined
import notes_app.composeapp.generated.resources.ic_explore_filled
import notes_app.composeapp.generated.resources.ic_explore_outlined
import notes_app.composeapp.generated.resources.ic_home_filled
import notes_app.composeapp.generated.resources.ic_home_outlined
import notes_app.composeapp.generated.resources.ic_star_filled
import notes_app.composeapp.generated.resources.ic_star_outlined
import org.jetbrains.compose.resources.vectorResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun BottomNavBarComponent(
    menus: List<MenuNavBarUi>,
    selectedMenuId: String,
    modifier: Modifier = Modifier,
    onMenuClick: (MenuNavBarUi) -> Unit,
    showLabel: Boolean = false
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        menus.forEach { menu ->
            MenuNavBar(
                menu = menu,
                onMenuClick = onMenuClick,
                isSelected = selectedMenuId == menu.id,
                showLabel = showLabel
            )
        }
    }
}

@Composable
fun MenuNavBar(
    menu: MenuNavBarUi,
    modifier: Modifier = Modifier,
    onMenuClick: (MenuNavBarUi) -> Unit,
    isSelected: Boolean = false,
    showLabel: Boolean = false
) {
    val selectedColor = if (isSelected) NyatetColor.mainColor100 else NyatetColor.greyColor100
    Column(
        modifier = modifier
            .height(IntrinsicSize.Max)
            .padding(vertical = 10.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable { onMenuClick(menu) }
            .padding(6.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = if (isSelected) vectorResource(menu.iconSelected) else vectorResource(menu.icon),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = selectedColor
        )
        if (showLabel) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = menu.name,
                style = if (isSelected) NyatetTypography.cardTitle else NyatetTypography.cardTitleNormal,
                color = selectedColor
            )
        }

    }
}

// --- PREVIEWS ---

// Mock data for our previews
val homeMenu = MenuNavBarUi(
    id = "home",
    name = "Home",
    icon = Res.drawable.ic_explore_outlined,
    iconSelected = Res.drawable.ic_explore_filled
)

val profileMenu = MenuNavBarUi(
    id = "profile",
    name = "Profile",
    icon = Res.drawable.ic_star_outlined,
    iconSelected = Res.drawable.ic_star_filled
)

val noteMenu = MenuNavBarUi(
    id = "note",
    name = "Profile",
    icon = Res.drawable.ic_home_outlined,
    iconSelected = Res.drawable.ic_home_filled
)

val addMenu = MenuNavBarUi(
    id = "add",
    name = "Profile",
    icon = Res.drawable.ic_add_outlined,
    iconSelected = Res.drawable.ic_add_outlined
)

@Preview(showBackground = true)
@Composable
private fun PreviewBottomNavBarComponent() {
    var selectedMenuId by remember { mutableStateOf("home") }
    NyatetTheme {
        BottomNavBarComponent(
            menus = listOf(homeMenu, profileMenu, noteMenu, addMenu),
            selectedMenuId = selectedMenuId,
            onMenuClick = { menu ->
                selectedMenuId = menu.id
            },
            showLabel = true
        )
    }
}

@Preview(showBackground = true, name = "1. States With Labels")
@Composable
private fun PreviewMenuNavBarWithLabels() {
    NyatetTheme {
        Row(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MenuNavBar(
                menu = homeMenu,
                isSelected = true,
                showLabel = true,
                onMenuClick = {}
            )
            MenuNavBar(
                menu = profileMenu,
                isSelected = false,
                showLabel = true,
                onMenuClick = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "2. States Without Labels")
@Composable
private fun PreviewMenuNavBarWithoutLabels() {
    NyatetTheme {
        Row(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MenuNavBar(
                menu = homeMenu,
                isSelected = true,
                showLabel = false,
                onMenuClick = {}
            )
            MenuNavBar(
                menu = profileMenu,
                isSelected = false,
                showLabel = false,
                onMenuClick = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "3. Full Navigation Bar Example")
@Composable
private fun PreviewFullNavBar() {
    NyatetTheme {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            MenuNavBar(
                menu = homeMenu,
                isSelected = true,
                onMenuClick = {}
            )
            MenuNavBar(
                menu = profileMenu,
                isSelected = false,
                onMenuClick = {}
            )
            // You could add more items here
        }
    }
}