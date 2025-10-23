package com.rasyidin.notes_app.data.local.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.rasyidin.notes_app.data.local.dao.NoteDao
import com.rasyidin.notes_app.data.local.entities.NoteEntity

@Database(
    entities = [
        NoteEntity::class
    ],
    version = 1
)
@ConstructedBy(NyatetDatabaseConstructor::class)
abstract class NyatetDatabase : RoomDatabase() {
    abstract fun getNotesDao(): NoteDao
}

@Suppress("KotlinNoActualForExpect")
expect object NyatetDatabaseConstructor : RoomDatabaseConstructor<NyatetDatabase> {
    override fun initialize(): NyatetDatabase
}