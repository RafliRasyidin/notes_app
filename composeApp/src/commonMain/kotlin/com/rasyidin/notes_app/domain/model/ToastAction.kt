package com.rasyidin.notes_app.domain.model

import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

object ToastAction {
    private var showToast: ((
        Boolean,
        String,
        ToastType,
        Duration
    ) -> Unit)? = null

    fun init(toastHandler: (
        Boolean,
        String,
        ToastType,
        Duration,
    ) -> Unit) {
        showToast = toastHandler
    }

    fun show(
        message: String,
        toastType: ToastType,
        duration: Duration = 2.seconds,
    ) {
        showToast?.invoke(true, message, toastType, duration)
    }

    fun hide() {
        showToast?.invoke(false, "", ToastType.Success, 2.seconds)
    }
}