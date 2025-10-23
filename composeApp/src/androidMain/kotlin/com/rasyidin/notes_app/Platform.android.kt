package com.rasyidin.notes_app

import android.os.Build
import org.koin.core.module.Module
import org.koin.dsl.module

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()
actual fun getDatabaseModule(): Module {
    return module {
        single {
            val builder = getDatabaseBuilder(get())
            getRoomDatabase(builder)
        }
    }
}