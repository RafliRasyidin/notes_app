package com.rasyidin.notes_app.data.repository

import com.rasyidin.notes_app.data.local.dao.NoteDao
import com.rasyidin.notes_app.data.local.mapper.toEntityForInsert
import com.rasyidin.notes_app.data.local.mapper.toEntityForUpdate
import com.rasyidin.notes_app.data.local.mapper.toNote
import com.rasyidin.notes_app.domain.model.Note
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.domain.utils.DataError
import com.rasyidin.notes_app.domain.utils.Result
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class NoteRepositoryImpl(
    private val noteDao: NoteDao
): NoteRepository {
    override fun getNotes(query: String): Flow<List<Note>> {
        val likeQueries = "%$query%"
        return noteDao.getNotes(likeQueries).map { it -> it.map { it.toNote() } }
    }

    override suspend fun getNote(id: Int): Note {
        return noteDao.getNote(id).toNote()
    }

    override suspend fun upsertNote(note: Note): Result<Long, DataError.Local> {
        return try {
            val isInsert = note.id == null
            val id = if (isInsert) {
                noteDao.upsert(note.toEntityForInsert())
            } else {
                noteDao.upsert(note.toEntityForUpdate())
            }
            Result.Success(id)
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            e.printStackTrace()
            Result.Failure(DataError.Local.UNKNOWN)
        }
    }

    override suspend fun deleteNote(id: Int): Result<Unit, DataError.Local> {
        return try {
            noteDao.delete(id)
            Result.Success(Unit)
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            e.printStackTrace()
            Result.Failure(DataError.Local.UNKNOWN)
        }
    }

    override fun getFavorites(query: String): Flow<List<Note>> {
        val likeQueries = "%$query%"
        return noteDao.getFavorites(likeQueries).map { it -> it.map { it.toNote() } }
    }

    override suspend fun addFavorite(id: Int): Result<Unit, DataError.Local> {
        return try {
            noteDao.addFavorite(id, Clock.System.now().toEpochMilliseconds())
            Result.Success(Unit)
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            e.printStackTrace()
            Result.Failure(DataError.Local.UNKNOWN)
        }
    }

    override suspend fun unfavorite(id: Int): Result<Unit, DataError.Local> {
        return try {
            noteDao.unfavorite(id, Clock.System.now().toEpochMilliseconds())
            Result.Success(Unit)
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            e.printStackTrace()
            Result.Failure(DataError.Local.UNKNOWN)
        }
    }
}