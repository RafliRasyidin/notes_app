package com.rasyidin.notes_app.presentations.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import kotlinx.coroutines.delay
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_splash
import org.jetbrains.compose.resources.painterResource

@Composable
fun SplashScreen(
    onSplashEnd: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(1000L)
        onSplashEnd()
    }
    SplashScreenContent()
}

@Composable
private fun SplashScreenContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NyatetColor.backgroundColor100),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(Res.drawable.ic_splash),
            contentDescription = null,
        )
    }
}