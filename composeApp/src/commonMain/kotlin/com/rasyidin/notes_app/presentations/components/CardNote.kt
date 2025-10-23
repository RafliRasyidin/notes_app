package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTheme
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import com.rasyidin.notes_app.utils.getCardNotePlaceholder
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_star_filled
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.vectorResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CardNote(
    identifier: String,
    title: String,
    content: String,
    banner: String,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    isFavorite: Boolean = false,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape((12.dp)))
            .background(NyatetColor.whiteColor100)
            .clickable { onClick(identifier) }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.2F)
                    .clip(RoundedCornerShape(12.dp))
            ) {
                if (banner.isNotEmpty()) {
                    AsyncImage(
                        model = banner,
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
                if (isFavorite) {
                    Box(
                        modifier = Modifier
                            .padding(top = 8.dp, end = 8.dp)
                            .clip(CircleShape)
                            .background(NyatetColor.whiteColor100)
                            .align(Alignment.TopEnd)
                    ) {
                        Icon(
                            imageVector = vectorResource(Res.drawable.ic_star_filled),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(2.dp)
                                .size(10.dp),
                            tint = NyatetColor.mainColor100
                        )
                    }
                }
            }
            Spacer(Modifier.width(20.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
                    .padding(end = 8.dp)
            ) {
                Text(
                    text = title,
                    style = NyatetTypography.titleCard01,
                    color = NyatetColor.darkColor100,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = content,
                    style = NyatetTypography.cardDesc01,
                    color = NyatetColor.descColor100,
                    maxLines = 2
                )
            }
        }
    }
}

// --- PREVIEWS ---

@Preview(showBackground = true, name = "1. CardNote with Banner Image")
@Composable
fun PreviewCardNoteWithBanner() {
    NyatetTheme {
        Box(Modifier.padding(16.dp)) { // Add padding for better viewing
            CardNote(
                identifier = "note-123",
                title = "My First Awesome Note Title",
                content = "This is the content of my very first awesome note. It might be a bit long to demonstrate text ellipsis.",
                banner = "https://picsum.photos/id/237/200/300", // A dummy image URL
                onClick = { id -> println("Clicked note: $id") },
                isFavorite = true
            )
        }
    }
}

@Preview(showBackground = true, name = "2. CardNote with Placeholder Image")
@Composable
fun PreviewCardNoteWithPlaceholder() {
    NyatetTheme {
        Box(Modifier.padding(16.dp)) {
            CardNote(
                identifier = "note-456",
                title = "A Note Without a Banner",
                content = "This note has some interesting content but no specific banner image provided, so it uses the default placeholder.",
                banner = "", // Empty banner string to trigger placeholder
                onClick = { id -> println("Clicked note: $id") },
                isFavorite = true
            )
        }
    }
}

@Preview(showBackground = true, name = "3. CardNote Long Content and Title")
@Composable
fun PreviewCardNoteLongText() {
    Box(Modifier.padding(16.dp)) {
        CardNote(
            identifier = "note-789",
            title = "An Extremely Long Title That Should Definitely Be Ellipsized Because It's Just Too Much",
            content = "This is an example of a note with very, very, very long content that needs to be truncated and ellipsized to fit within the two-line limit set for the description in the CardNote component.",
            banner = "https://picsum.photos/id/1084/200/300",
            onClick = { id -> println("Clicked note: $id") }
        )
    }
}

@Preview(showBackground = true, name = "4. CardNote Short Content")
@Composable
fun PreviewCardNoteShortContent() {
    Box(Modifier.padding(16.dp)) {
        CardNote(
            identifier = "note-010",
            title = "Short Note",
            content = "Just a quick idea.",
            banner = "https://picsum.photos/id/1025/200/300",
            onClick = { id -> println("Clicked note: $id") }
        )
    }
}