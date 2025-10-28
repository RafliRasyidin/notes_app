package com.rasyidin.notes_app.presentations.screens.explore

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.rasyidin.notes_app.domain.model.MenuExploreUi
import com.rasyidin.notes_app.presentations.components.MenuItemComponent
import com.rasyidin.notes_app.presentations.components.drawPremiumBackground
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import com.rasyidin.notes_app.utils.getCardNotePlaceholder
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_crown
import notes_app.composeapp.generated.resources.img_upgrade_premium
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.vectorResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ExploreScreen(
    viewModel: ExploreViewModel = koinViewModel()
) {
    ExploreContent(
        uiState = viewModel.uiState,
        onCardPremiumClick = {},
        onMenuClick = {}
    )
}

@Composable
private fun ExploreContent(
    uiState: ExploreState,
    onCardPremiumClick: () -> Unit,
    onMenuClick: (MenuExploreUi) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NyatetColor.backgroundColor100)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            ProfilePictureSection(
                profilePicture = uiState.profilePicture,
                name = uiState.name,
                country = uiState.country,
                isPremium = uiState.isPremium
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Options",
                style = NyatetTypography.cardDesc01,
                color = NyatetColor.greyColor100,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            CardPremium(
                isPremium = uiState.isPremium,
                onClick = onCardPremiumClick
            )
            Spacer(Modifier.height(16.dp))
            MenusExplore(
                menus = uiState.options,
                onItemClick = onMenuClick
            )
        }
    }
}

@Composable
private fun ProfilePictureSection(
    profilePicture: String,
    name: String,
    country: String,
    isPremium: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.3F)
                .fillMaxSize(0.2F)
                .widthIn(max = 100.dp)
                .clip(RoundedCornerShape(12.dp))
        ) {
            if (profilePicture.isNotEmpty()) {
                AsyncImage(
                    model = profilePicture,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Image(
                    painter = painterResource(getCardNotePlaceholder()),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }
        Spacer(modifier = Modifier.width(20.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.Start
        ) {
            if (isPremium) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = vectorResource(Res.drawable.ic_crown),
                        modifier = Modifier.size(14.dp),
                        contentDescription = null,
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = "Premium",
                        style = NyatetTypography.labelDesc,
                        color = NyatetColor.mainColor100,
                        modifier = Modifier.weight(1F)
                    )
                }
                Spacer(Modifier.height(4.dp))
            }
            Text(
                text = name.ifBlank { "Login First" },
                style = NyatetTypography.titleBold01,
                color = NyatetColor.darkColor100,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = country.ifBlank { "Unknown" },
                style = NyatetTypography.cardDesc01,
                color = NyatetColor.greyColor100,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun CardPremium(
    isPremium: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Max)
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() }
            .drawPremiumBackground()
            .padding(16.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1F),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isPremium) "Premium" else "Upgrade to Prime",
                style = NyatetTypography.titleBanner,
                color = NyatetColor.whiteColor100,
            )
            Text(
                text = "See All",
                style = NyatetTypography.labelDesc,
                color = NyatetColor.whiteColor100,
                textDecoration = TextDecoration.Underline
            )
        }
        Spacer(Modifier.width(16.dp))
        Image(
            imageVector = vectorResource(Res.drawable.img_upgrade_premium),
            contentDescription = null,
            modifier = Modifier.size(64.dp)
        )
    }
}

@Composable
private fun MenusExplore(
    menus: List<MenuExploreUi>,
    onItemClick: (MenuExploreUi) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(menus) { menu ->
            MenuItemComponent(
                name = menu.name,
                icon = vectorResource(menu.icon),
                onClick = { onItemClick(menu) }
            )
        }
    }
}