package com.rasyidin.notes_app.presentations.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rasyidin.notes_app.domain.model.ToastAction
import com.rasyidin.notes_app.domain.model.ToastType
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun ToastHost() {
    var isVisible by remember { mutableStateOf(false) }
    var toastDuration by remember { mutableStateOf(1.seconds) }
    var toastType by remember { mutableStateOf(ToastType.Success) }
    var toastMessage by remember { mutableStateOf("") }
    LaunchedEffect(isVisible) {
        ToastAction.init { showToast, message, type, duration->
            isVisible = showToast
            toastMessage = message
            toastType = type
            toastDuration = duration
        }
        delay(toastDuration)
        if (isVisible) {
            isVisible = false
            ToastAction.hide()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 16.dp)
            .padding(bottom = 32.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        ToastComponent(
            type = toastType,
            message = toastMessage,
            isVisible = isVisible,
        )
    }
}