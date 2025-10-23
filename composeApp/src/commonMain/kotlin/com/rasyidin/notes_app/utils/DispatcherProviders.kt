package com.rasyidin.notes_app.utils

import kotlinx.coroutines.CoroutineDispatcher

interface DispatcherProviders {
    val main: CoroutineDispatcher
    val io: CoroutineDispatcher
    val default: CoroutineDispatcher
}