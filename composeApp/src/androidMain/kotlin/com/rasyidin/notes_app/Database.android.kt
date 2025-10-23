package com.rasyidin.notes_app

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.rasyidin.notes_app.data.local.db.NyatetDatabase

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<NyatetDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath("nyatet.db")
    return Room.databaseBuilder<NyatetDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )
}