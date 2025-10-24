package com.rasyidin.notes_app.repository

import app.cash.turbine.test
import com.rasyidin.notes_app.data.local.dao.NoteDao
import com.rasyidin.notes_app.data.local.mapper.toEntityForUpdate
import com.rasyidin.notes_app.data.local.mapper.toNote
import com.rasyidin.notes_app.data.repository.NoteRepositoryImpl
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.domain.utils.Result
import com.rasyidin.notes_app.fake.FakeNoteDao
import com.rasyidin.notes_app.utils.DummyData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.collections.emptyList
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class NoteRepositoryTest : KoinTest {

    private val testDispatcher = StandardTestDispatcher()
    private val fakeDao = FakeNoteDao()
    private val repository: NoteRepository by inject()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        val testModule = module {
            single<NoteDao> { fakeDao }
            factory<NoteRepository> { NoteRepositoryImpl(get()) }
        }
        startKoin {
            modules(testModule)
        }
    }

    @AfterTest
    fun tearDown() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun `When getNotes with empty query string should return all data`() {
        runTest {
            fakeDao.initializeData(DummyData.getNotesEntity())
            repository.getNotes("").test {
                val data = awaitItem()
                assertEquals(DummyData.getNotesEntity().size, data.size)
            }
        }
    }

    @Test
    fun `When getNotes with query contain something should return data that like to the query`() {
        runTest {
            val dummy = DummyData.getNotesEntity()
            fakeDao.initializeData(dummy)
            repository.getNotes("Meeting").test {
                val data = awaitItem()
                assertEquals(1, data.size)
                assertEquals(dummy.first(), data.first().toEntityForUpdate())
            }
        }
    }

    @Test
    fun `When getNote with id should return data`() {
        runTest {
            val dummy = DummyData.getNotesEntity()
            fakeDao.initializeData(dummy)
            val data = repository.getNote(1)
            val expectedData = dummy.first()
            advanceUntilIdle()
            assertEquals(expectedData, data.toEntityForUpdate())
        }
    }

    @Test
    fun `When upsertNote for an insert a new note success should return Result Success with id`() {
        runTest {
            var insertNewNote = DummyData.getNotes().first().copy(id = null)
            val result = repository.upsertNote(insertNewNote)
            advanceUntilIdle()
            val successInsert = result is Result.Success
            assertEquals(true, successInsert)

            val insertedId = (result as Result.Success).data
            assertEquals(0, insertedId)

            insertNewNote = insertNewNote.copy(id = insertedId.toInt())
            val data = repository.getNote(insertedId.toInt())
            advanceUntilIdle()
            assertEquals(insertNewNote, data)
        }
    }

    @Test
    fun `When upsertNote for an update note success should return Result Success with id`() {
        fakeDao.initializeData(DummyData.getNotesEntity())
        runTest {
            val updateNote = DummyData.getNotes().last().copy(
                title = "Sang sang"
            )
            val result = repository.upsertNote(updateNote)
            advanceUntilIdle()
            val successUpdate = result is Result.Success
            assertEquals(true, successUpdate)

            val updatedId = (result as Result.Success).data.toInt()
            assertEquals(updateNote.id, updatedId)

            val data = repository.getNote(updateNote.id!!)
            advanceUntilIdle()
            assertEquals(updateNote, data)
        }
    }

    @Test
    fun `When upsertNote for an update failed should return Result Error`() {
        runTest {
            fakeDao.initializeData(DummyData.getNotesEntity())
            val updateNote = DummyData.getNotes().last().copy(
                title = "Sang sang"
            )
            fakeDao.throwError()
            val result = repository.upsertNote(updateNote)
            advanceUntilIdle()
            val failedUpdate = result is Result.Failure
            assertEquals(true, failedUpdate)
        }
    }

    @Test
    fun `When upsertNote for an insert a new note failed should return Result Error`() {
        runTest {
            val insertNewNote = DummyData.getNotes().first().copy(id = null)
            fakeDao.throwError()
            
            val result = repository.upsertNote(insertNewNote)
            advanceUntilIdle()
            val failedInsert = result is Result.Failure
            assertEquals(true, failedInsert)
        }
    }

    @Test
    fun `When deleteNote success should return Result Success`() {
        runTest {
            fakeDao.initializeData(DummyData.getNotesEntity())

            val note = DummyData.getNotesEntity().first()
            val result = repository.deleteNote(note.id!!)
            advanceUntilIdle()

            val successDelete = result is Result.Success
            assertEquals(true, successDelete)
        }
    }

    @Test
    fun `When deleteNote failed should return Result Success`() {
        runTest {
            fakeDao.initializeData(DummyData.getNotesEntity())
            fakeDao.throwError()
            val note = DummyData.getNotesEntity().first()
            val result = repository.deleteNote(note.id!!)
            advanceUntilIdle()

            val failedDelete = result is Result.Failure
            assertEquals(true, failedDelete)
        }
    }

    @Test
    fun `When getFavorites but empty should return empty list`() {
        runTest {
            repository.getNotes("").test {
                val notes = awaitItem()
                assertEquals(emptyList(), notes)
            }
        }
    }

    @Test
    fun `When getFavorites with empty string query and favorites data exist should return all data`() {
        runTest {
            val testData = DummyData.getFavoriteNotesEntity()
            fakeDao.initializeData(testData)
            repository.getNotes("").test {
                val notes = awaitItem()
                assertEquals(testData.map { it.toNote() }, notes)
            }
        }
    }

    @Test
    fun `When getFavorites with string query and favorites data exist should return the data that match the query`() {
        runTest {
            val testData = DummyData.getFavoriteNotesEntity()
            fakeDao.initializeData(testData)
            repository.getFavorites("meeting").test {
                val notes = awaitItem()
                val favoriteNote = testData.first().toNote()
                assertEquals(listOf(favoriteNote), notes)
            }
        }
    }

    @Test
    fun `When addFavorite success then should return Result Success and the flag isFavorite is true`() {
        runTest {
            val testData = DummyData.getNotesEntity()
            val favoriteNote = testData.first()
            fakeDao.initializeData(testData)

            val result = repository.addFavorite(favoriteNote.id!!)
            val addFavoriteSuccess = result is Result.Success
            assertEquals(true, addFavoriteSuccess)

            val favoritedNote = repository.getNote(favoriteNote.id)
            assertEquals(true, favoritedNote.isFavorite)
        }
    }

    @Test
    fun `When addFavorite failed then should return Result Failed and the flag isFavorite stays false`() {
        runTest {
            val testData = DummyData.getNotesEntity()
            val favoriteNote = testData.first()
            fakeDao.initializeData(testData)
            fakeDao.throwError()

            val result = repository.addFavorite(favoriteNote.id!!)
            val resultFailed = result is Result.Failure
            assertEquals(true, resultFailed)

            val failedUpdateNote = repository.getNote(favoriteNote.id)
            assertEquals(false, failedUpdateNote.isFavorite)
        }
    }

    @Test
    fun `When unfavorite success then should return Result Success and the flag isFavorite updated to false`() {
        runTest {
            val testData = DummyData.getFavoriteNotesEntity()
            val unfavoriteNote = testData.first()
            fakeDao.initializeData(testData)

            assertEquals(true, unfavoriteNote.isFavorite == 1)

            val result = repository.unfavorite(unfavoriteNote.id!!)
            val resultSuccess = result is Result.Success
            assertEquals(true, resultSuccess)

            val updatedNote = repository.getNote(unfavoriteNote.id)
            assertEquals(false, updatedNote.isFavorite)
        }
    }

    @Test
    fun `When unfavorite failed then should return Result Failed and the flag isFavorite stays true`() {
        runTest {
            val testData = DummyData.getFavoriteNotesEntity()
            val unfavoriteNote = testData.first()
            fakeDao.initializeData(testData)

            assertEquals(true, unfavoriteNote.isFavorite == 1)

            fakeDao.throwError()
            val result = repository.unfavorite(unfavoriteNote.id!!)
            val resultFailed = result is Result.Failure
            assertEquals(true, resultFailed)

            val failedUpdateNote = repository.getNote(unfavoriteNote.id)
            assertEquals(true, failedUpdateNote.isFavorite)
        }
    }
}