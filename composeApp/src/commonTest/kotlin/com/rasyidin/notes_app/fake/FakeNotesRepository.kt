package com.rasyidin.notes_app.fake

import com.rasyidin.notes_app.domain.model.Note
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.domain.utils.DataError
import com.rasyidin.notes_app.domain.utils.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class FakeNotesRepository : NoteRepository {
    private val notes = MutableStateFlow(emptyList<Note>())
    private var currentId = -1
    private var shouldThrowError = false

    override fun getNotes(query: String): Flow<List<Note>> {
        if (query.isBlank()) return notes.asStateFlow()
        val result = notes.map { noteEntities ->
            noteEntities.filter { noteEntity ->
                noteEntity.title.contains(query, ignoreCase = true) ||
                noteEntity.content.contains(query, ignoreCase = true)
            }
        }
        println("Result Notes: $result")
        return result
    }

    override suspend fun getNote(id: Int): Note {
        return notes.value.first { noteEntity ->
            noteEntity.id == id
        }
    }

    override suspend fun upsertNote(note: Note): Result<Long, DataError.Local> {
        if (shouldThrowError) return Result.Failure(DataError.Local.UNKNOWN)
        val isInsertNote = note.id == null
        val updatedNote = if (isInsertNote) {
            note.copy(
                id = currentId++
            )
        } else note
        notes.update { currentNotes ->
            if (isInsertNote) {
                return@update currentNotes + updatedNote
            }

            val existingIndex = currentNotes.indexOfFirst { it.id == note.id }
            if (existingIndex != -1) {
                return@update currentNotes.toMutableList().apply {
                    this[existingIndex] = updatedNote
                }
            }
            currentNotes
        }
        return Result.Success(updatedNote.id?.toLong() ?: currentId.toLong())
    }

    override suspend fun deleteNote(id: Int): Result<Unit, DataError.Local> {
        if (shouldThrowError) return Result.Failure(DataError.Local.UNKNOWN)
        notes.update { currentNotes ->
            currentNotes.filterNot { noteEntity ->
                noteEntity.id == id
            }
        }
        return Result.Success(Unit)
    }

    override fun getFavorites(query: String): Flow<List<Note>> {
        val favoriteNotes = notes.map { fullNotes ->
            fullNotes.filter { it.isFavorite }
        }
        if (query.isBlank()) return favoriteNotes
        return favoriteNotes.map { notes ->
            notes.filter { note ->
                note.title.contains(query) ||
                note.content.contains(query)
            }
        }
    }

    override suspend fun addFavorite(id: Int): Result<Unit, DataError.Local> {
        if (shouldThrowError) return Result.Failure(DataError.Local.UNKNOWN)
        val note = getNote(id)
        val updatedNote = note.copy(
            updatedAt = Clock.System.now().toEpochMilliseconds(),
            isFavorite = true
        )
        notes.update { currentNotes ->
            val existingIndex = currentNotes.indexOf(note)
            if (existingIndex == -1) return@update currentNotes
            currentNotes.toMutableList().apply {
                this[existingIndex] = updatedNote
            }
        }
        return Result.Success(Unit)
    }

    override suspend fun unfavorite(id: Int): Result<Unit, DataError.Local> {
        if (shouldThrowError) return Result.Failure(DataError.Local.UNKNOWN)
        val noteEntity = getNote(id)
        val updatedNote = noteEntity.copy(
            updatedAt = Clock.System.now().toEpochMilliseconds(),
            isFavorite = false
        )
        notes.update { currentNotes ->
            val existingIndex = currentNotes.indexOf(noteEntity)
            if (existingIndex == -1) return@update currentNotes
            currentNotes.toMutableList().apply {
                this[existingIndex] = updatedNote
            }
        }
        return Result.Success(Unit)
    }

    fun throwError(throwError: Boolean) {
        shouldThrowError = throwError
    }

    fun initializeData(data: List<Note>) {
        notes.update { currentList ->
            currentList + data
        }
    }

    fun clearData() {
        notes.update { emptyList() }
    }
}