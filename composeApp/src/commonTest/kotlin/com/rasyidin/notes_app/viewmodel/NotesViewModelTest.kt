package com.rasyidin.notes_app.viewmodel

import app.cash.turbine.test
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.fake.FakeNotesRepository
import com.rasyidin.notes_app.presentations.screens.notes.NoteAction
import com.rasyidin.notes_app.presentations.screens.notes.NoteEvent
import com.rasyidin.notes_app.presentations.screens.notes.NotesViewModel
import com.rasyidin.notes_app.utils.DummyData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals


class NotesViewModelTest: KoinTest {

    private val testDispatcher = StandardTestDispatcher()
    private val fakeRepository = FakeNotesRepository()
    private val viewModel: NotesViewModel by inject()

    @OptIn(ExperimentalCoroutinesApi::class)
    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        val testModules = module {
            single<NoteRepository> { fakeRepository }
            factoryOf(::NotesViewModel)
        }
        fakeRepository.initializeData(DummyData.getNotes())
        startKoin {
            modules(testModules)
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @AfterTest
    fun tearDown() {
        fakeRepository.clearData()
        fakeRepository.throwError(false)
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun `When NoteActionSearchNotes triggered should return notes based on queries parameter`() = runTest(testDispatcher) {
        viewModel.uiState.test {
            awaitItem()
            viewModel.onAction(NoteAction.SearchNotes(""))

            val data = awaitItem()

            assertEquals(DummyData.getNotes(), data.notes)

            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `When NoteActionAddFavorite triggered and success should update the selected note isFavorite value to true on database`() = runTest {
        val testData = DummyData.getNotes()
        val updatedFavoriteNote = testData.first()
        viewModel.uiState.test {
            awaitItem()
            viewModel.onAction(NoteAction.AddFavorite(updatedFavoriteNote.id ?: 0))
            val uiState = awaitItem()
            val newFavoriteNote = uiState.notes.first()
            assertEquals(true, newFavoriteNote.isFavorite)

            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `When NoteActionUnfavorite triggered and success should update the selected note isFavorite value to false on database`() {
        runTest {
            val testData = DummyData.getNotes()
            val updateFavoriteNote = testData[1]
            viewModel.uiState.test {
                awaitItem()

                // Should be true in the first state
                assertEquals(true, updateFavoriteNote.isFavorite)

                viewModel.onAction(NoteAction.Unfavorite(updateFavoriteNote.id ?: 0))

                val updatedState = awaitItem()
                assertEquals(false, updatedState.notes[1].isFavorite)

                cancelAndConsumeRemainingEvents()
            }
        }
    }

    @Test
    fun `When NoteActionDelete triggered and success should delete the selected note from database`() {
        runTest {
            val testData = DummyData.getNotes()
            val dataShouldBeDelete = testData[2]
            viewModel.uiState.test {
                awaitItem()

                viewModel.onAction(NoteAction.SearchNotes(""))
                var state = awaitItem()

                val notDeletedYet = state.notes.find { it.id == dataShouldBeDelete.id } != null
                assertEquals(true, notDeletedYet)
                assertEquals(5, testData.size)

                viewModel.onAction(NoteAction.Delete(dataShouldBeDelete.id ?: 0))

                state = awaitItem()
                assertEquals(4, state.notes.size)

                val deletedNote = state.notes.find { it.id == dataShouldBeDelete.id } == null
                assertEquals(true, deletedNote)

                cancelAndConsumeRemainingEvents()
            }
        }
    }

    @Test
    fun `When NoteActionSearchNote triggered to search note but does not exist on database should be return empty list`() {
        runTest {
            viewModel.uiState.test {
                awaitItem()

                viewModel.onAction(NoteAction.SearchNotes("alkjdlwajdlkajwldj"))

                val state = awaitItem()
                assertEquals(emptyList(), state.notes)

                cancelAndConsumeRemainingEvents()
            }
        }
    }

    @Test
    fun `When NoteActionAddFavorite triggered but failed to add note should return Error`() {
        runTest {
            fakeRepository.throwError(true)
            viewModel.event.test {

                viewModel.onAction(NoteAction.SearchNotes(""))
                viewModel.onAction(NoteAction.AddFavorite(0))

                val event = awaitItem()
                val failedAddFavorite = event is NoteEvent.FailedAddFavorite

                assertEquals(true, failedAddFavorite)

                cancelAndConsumeRemainingEvents()
            }
        }
    }

    @Test
    fun `When NoteActionUnfavorite triggered but failed to remove favorite should return Error`() {
        runTest {
            fakeRepository.throwError(true)
            viewModel.event.test {
                viewModel.onAction(NoteAction.SearchNotes(""))
                viewModel.onAction(NoteAction.Unfavorite(0))

                val event = awaitItem()
                val failedUnfavorite = event is NoteEvent.FailedUnfavorite

                assertEquals(true, failedUnfavorite)

                cancelAndConsumeRemainingEvents()
            }
        }
    }

    @Test
    fun `When NoteActionDelete Triggered but failed to delete note should return Error`() {
        runTest {
            fakeRepository.throwError(true)
            viewModel.event.test {
                viewModel.onAction(NoteAction.SearchNotes(""))
                viewModel.onAction(NoteAction.Delete(0))

                val event = awaitItem()
                val failedUnfavorite = event is NoteEvent.FailedDeleteNote

                assertEquals(true, failedUnfavorite)

                cancelAndConsumeRemainingEvents()
            }
        }
    }

}