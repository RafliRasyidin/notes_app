package com.rasyidin.notes_app.presentations.themes

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

@Composable
fun NyatetTheme(
    content: @Composable () -> Unit
) {
    FixedFontScaleContent {
        MaterialTheme {
            content()
        }
    }
}

@Composable
fun FixedFontScaleContent(content: @Composable () -> Unit) {
    val currentDensity = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(
            density = currentDensity.density,
            fontScale = 1f // ⛔ font scale device diabaikan
        )
    ) {
        content()
    }
}