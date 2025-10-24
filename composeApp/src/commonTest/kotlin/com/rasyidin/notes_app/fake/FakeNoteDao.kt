package com.rasyidin.notes_app.fake

import com.rasyidin.notes_app.data.local.dao.NoteDao
import com.rasyidin.notes_app.data.local.entities.NoteEntity
import kotlinx.coroutines.flow.*

class FakeNoteDao : NoteDao {

    private val notes: MutableStateFlow<List<NoteEntity>> = MutableStateFlow(emptyList())
    private var currentId: Int = -1
    private var throwError: Boolean = false

    override fun getNotes(query: String): Flow<List<NoteEntity>> {
        if (query.isBlank() || query == "%" || query == "%%") return notes.asStateFlow()
        val realQuery = query.removeSurrounding("%")
        return notes.map { noteEntities ->
            noteEntities.filter { noteEntity ->
                noteEntity.title.contains(realQuery, ignoreCase = true) ||
                noteEntity.content.contains(realQuery, ignoreCase = true)
            }
        }
    }

    override suspend fun getNote(id: Int): NoteEntity {
        return notes.value.first { noteEntity ->
            noteEntity.id == id
        }
    }

    override suspend fun upsert(noteEntity: NoteEntity): Long {
        if (throwError) throw Exception("Custom Exception")
        val isInsertNote = noteEntity.id == null
        val updatedNote = if (isInsertNote) {
            currentId += 1
            noteEntity.copy(
                id = currentId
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
        if (throwError) throw Exception("Custom Exception")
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
        if (query.isBlank() || query == "%" || query == "%%") return notes.asStateFlow()
        val realQuery = query.removeSurrounding("%")
        return favoriteNotes.map { noteEntities ->
            noteEntities.filter { noteEntity ->
                noteEntity.title.contains(realQuery, ignoreCase = true) ||
                noteEntity.content.contains(realQuery, ignoreCase = true)
            }
        }
    }

    override suspend fun addFavorite(id: Int, updatedAt: Long) {
        if (throwError) throw Exception("Custom Exception")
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
        if (throwError) throw Exception("Custom Exception")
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

    fun throwError() {
        throwError = true
    }

    fun initializeData(data: List<NoteEntity>) {
        notes.update { currentList ->
            currentList + data
        }
    }

    fun clearData() {
        notes.update { emptyList() }
    }
}