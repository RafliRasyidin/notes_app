package com.rasyidin.notes_app

import org.koin.core.module.Module

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect fun getDatabaseModule(): Module