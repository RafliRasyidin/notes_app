package com.rasyidin.notes_app.domain.repository

import com.rasyidin.notes_app.domain.model.Note
import com.rasyidin.notes_app.domain.utils.DataError
import com.rasyidin.notes_app.domain.utils.Result
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getNotes(query: String): Flow<List<Note>>
    suspend fun getNote(id: Int): Note
    suspend fun upsertNote(note: Note): Result<Long, DataError.Local>
    suspend fun deleteNote(id: Int): Result<Unit, DataError.Local>
    fun getFavorites(query: String): Flow<List<Note>>
    suspend fun addFavorite(id: Int): Result<Unit, DataError.Local>
    suspend fun unfavorite(id: Int): Result<Unit, DataError.Local>
}