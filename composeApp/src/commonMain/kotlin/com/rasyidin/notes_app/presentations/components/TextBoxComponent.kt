package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTheme
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun TextBoxComponent(
    text: String,
    modifier: Modifier = Modifier,
    onTextChange: (String) -> Unit = {},
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Done,
    keyboardActions: KeyboardActions = KeyboardActions(),
    maxLength: Int = Int.MAX_VALUE,
    hint: String = "",
    leadingIcon: ImageVector = Icons.Rounded.Search
) {
    var textComponent by remember { mutableStateOf(text) }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(NyatetColor.whiteColor100),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = leadingIcon,
                modifier = Modifier.size(24.dp),
                contentDescription = null
            )
            Spacer(Modifier.width(20.dp))
            BasicTextField(
                modifier = Modifier.fillMaxWidth(),
                value = textComponent,
                onValueChange = { newText ->
                    if (newText.length >= maxLength) return@BasicTextField
                    textComponent = newText
                    onTextChange(textComponent)
                },
                singleLine = true,
                textStyle = NyatetTypography.cardTitleNormal.copy(
                    color = NyatetColor.darkColor100
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = keyboardType,
                    imeAction = imeAction
                ),
                keyboardActions = keyboardActions,
                decorationBox = { innerTextField ->
                    if (hint.isNotEmpty() && textComponent.isEmpty()) {
                        Text(
                            text = hint,
                            style = NyatetTypography.cardTitleNormal.copy(
                                color = NyatetColor.greyColor100
                            ),
                        )
                    }
                    innerTextField()
                },
                cursorBrush = Brush.linearGradient(
                    colors = listOf(
                        NyatetColor.mainColor100,
                        NyatetColor.mainColor100
                    )
                )
            )
        }
    }
}

// --- PREVIEWS ---

@Preview(showBackground = true, widthDp = 320)
@Composable
private fun PreviewTextBoxWithHint() {
    NyatetTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            TextBoxComponent(
                text = "",
                hint = "Search for notes..."
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
private fun PreviewTextBoxWithInput() {
    NyatetTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            TextBoxComponent(
                text = "My meeting notes",
                hint = "Search for notes..."
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
private fun PreviewTextBoxWithCustomIcon() {
    NyatetTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            TextBoxComponent(
                text = "",
                hint = "Enter your email",
                leadingIcon = Icons.Default.Email,
                keyboardType = KeyboardType.Email
            )
        }
    }
}