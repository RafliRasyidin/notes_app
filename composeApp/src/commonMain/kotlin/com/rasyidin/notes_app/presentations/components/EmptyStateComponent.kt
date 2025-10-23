package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTheme
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.img_empty_state
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun EmptyStateComponent(
    title: String,
    description: String,
    image: DrawableResource,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = title,
            style = NyatetTypography.titleBanner,
            color = NyatetColor.darkColor100,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = description,
            style = NyatetTypography.desc01,
            color = NyatetColor.greyColor100,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewEmptyStateComponent() {
    NyatetTheme {
        EmptyStateComponent(
            title = "Empty State Title",
            description = "Empty State Description",
            image = Res.drawable.img_empty_state
        )
    }
}