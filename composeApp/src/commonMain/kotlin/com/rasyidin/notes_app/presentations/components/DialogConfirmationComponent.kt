package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTheme
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DialogConfirmationComponent(
    title: String,
    description: String,
    positiveButton: String,
    negativeButton: String,
    modifier: Modifier = Modifier,
    onPositiveButtonClick: () -> Unit = {},
    onNegativeButtonClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(NyatetColor.whiteColor100)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = title,
                style = NyatetTypography.titleBold02,
                color = NyatetColor.darkColor100,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = description,
                style = NyatetTypography.desc01,
                color = NyatetColor.darkColor100
            )
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                NyatetButtonOutlined(
                    text = negativeButton,
                    onClick = onNegativeButtonClick
                )
                Spacer(Modifier.width(16.dp))
                NyatetButton(
                    text = positiveButton,
                    onClick = onPositiveButtonClick
                )
            }
        }
    }
}

// --- PREVIEWS ---

/**
 * A helper wrapper to make the dialog preview look more realistic
 * by placing it on a semi-transparent background.
 */
@Composable
private fun DialogPreviewWrapper(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.6f)),
        contentAlignment = Alignment.Center
    ) {
        Box(modifier = Modifier.padding(horizontal = 24.dp)) {
            content()
        }
    }
}


@Preview(showBackground = true, name = "1. Standard Confirmation")
@Composable
fun PreviewDialogConfirmationStandard() {
    NyatetTheme {
        DialogPreviewWrapper {
            DialogConfirmationComponent(
                title = "Confirm Action",
                description = "Are you sure you want to perform this action?",
                positiveButton = "Confirm",
                negativeButton = "Cancel"
            )
        }
    }
}

@Preview(showBackground = true, name = "2. Destructive Action")
@Composable
fun PreviewDialogConfirmationDestructive() {
    NyatetTheme {
        DialogPreviewWrapper {
            DialogConfirmationComponent(
                title = "Delete Note?",
                description = "This action cannot be undone. All data will be permanently lost.",
                positiveButton = "Delete",
                negativeButton = "Keep"
            )
        }
    }
}