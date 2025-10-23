package com.rasyidin.notes_app.fake

import com.rasyidin.notes_app.data.local.dao.NoteDao
import com.rasyidin.notes_app.data.local.entities.NoteEntity
import kotlinx.coroutines.flow.*

class FakeNoteDao : NoteDao {

    private val notes: MutableStateFlow<List<NoteEntity>> = MutableStateFlow(emptyList())
    private var currentId: Int = -1

    override fun getNotes(query: String): Flow<List<NoteEntity>> {
        if (query.isBlank()) return notes.asStateFlow()
        return notes.map { noteEntities ->
            noteEntities.filter { noteEntity ->
                noteEntity.title.contains(query, ignoreCase = true) ||
                noteEntity.content.contains(query, ignoreCase = true)
            }
        }
    }

    override suspend fun getNote(id: Int): NoteEntity {
        return notes.value.first { noteEntity ->
            noteEntity.id == id
        }
    }

    override suspend fun upsert(noteEntity: NoteEntity): Long {
        val isInsertNote = noteEntity.id == null
        val updatedNote = if (isInsertNote) {
            noteEntity.copy(
                id = currentId++
            )
        } else noteEntity
        notes.update { currentNotes ->
            if (isInsertNote) {
                return@update currentNotes + updatedNote
            }

            val existingIndex = currentNotes.indexOfFirst { it.id == noteEntity.id }
            if (existingIndex != -1) {
                return@update currentNotes.toMutableList().apply {
                    this[existingIndex] = updatedNote
                }
            }
            currentNotes
        }
        return updatedNote.id?.toLong() ?: currentId.toLong()
    }

    override suspend fun delete(id: Int) {
        notes.update { currentNotes ->
            currentNotes.filterNot { noteEntity ->
                noteEntity.id == id
            }
        }
    }

    override fun getFavorites(query: String): Flow<List<NoteEntity>> {
        val favoriteNotes = notes.map { fullNotes ->
            fullNotes.filter { it.isFavorite == 1 }
        }
        if (query.isBlank()) return favoriteNotes
        return favoriteNotes.map { noteEntities ->
            noteEntities.filter { noteEntity ->
                noteEntity.title.contains(query) ||
                noteEntity.content.contains(query)
            }
        }
    }

    override suspend fun addFavorite(id: Int, updatedAt: Long) {
        val noteEntity = getNote(id)
        val updatedNote = noteEntity.copy(
            updatedAt = updatedAt,
            isFavorite = 1
        )
        notes.update { currentNotes ->
            val existingIndex = currentNotes.indexOf(noteEntity)
            if (existingIndex == -1) return@update currentNotes
            currentNotes.toMutableList().apply {
                this[existingIndex] = updatedNote
            }
        }
    }

    override suspend fun unfavorite(id: Int, updatedAt: Long) {
        val noteEntity = getNote(id)
        val updatedNote = noteEntity.copy(
            updatedAt = updatedAt,
            isFavorite = 0
        )
        notes.update { currentNotes ->
            val existingIndex = currentNotes.indexOf(noteEntity)
            if (existingIndex == -1) return@update currentNotes
            currentNotes.toMutableList().apply {
                this[existingIndex] = updatedNote
            }
        }
    }

}