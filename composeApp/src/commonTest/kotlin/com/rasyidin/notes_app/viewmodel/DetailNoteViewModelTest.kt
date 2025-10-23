package com.rasyidin.notes_app.viewmodel

import app.cash.turbine.test
import com.rasyidin.notes_app.domain.model.Note
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.fake.FakeNotesRepository
import com.rasyidin.notes_app.presentations.screens.detail_note.DetailNoteAction
import com.rasyidin.notes_app.presentations.screens.detail_note.DetailNoteEvent
import com.rasyidin.notes_app.presentations.screens.detail_note.DetailNoteViewModel
import com.rasyidin.notes_app.presentations.screens.detail_note.NoteState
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
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class DetailNoteViewModelTest: KoinTest {

    private val testDispatcher = StandardTestDispatcher()
    private val fakeRepository = FakeNotesRepository()
    private val viewModel: DetailNoteViewModel by inject()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        val testModule = module {
            single<NoteRepository> { fakeRepository }
            factoryOf(::DetailNoteViewModel)
        }
        fakeRepository.initializeData(DummyData.getNotes())
        startKoin {
            modules(testModule)
        }
    }

    @AfterTest
    fun tearDown() {
        fakeRepository.clearData()
        fakeRepository.throwError(false)
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun `When getDetailNote called then uiState is updated with note data`() {
        runTest(testDispatcher) {
            val detailNoteDummy = DummyData.getNotes().first()

            viewModel.setNoteId(detailNoteDummy.id ?: 0)
            assertEquals(NoteState.Reading, viewModel.uiState.state)

            viewModel.getNoteDetail()
            advanceUntilIdle()

            assertEquals(detailNoteDummy.title, viewModel.uiState.title)
            assertEquals(detailNoteDummy.id, viewModel.uiState.id)
            assertEquals(detailNoteDummy.content, viewModel.uiState.content)
        }
    }

    @Test
    fun `When delete note success then DeleteSuccessful event is sent`() {
        runTest {
            val deleteNoteDummy = DummyData.getNotes().first()

            viewModel.setNoteId(deleteNoteDummy.id ?: 0)
            assertEquals(NoteState.Reading, viewModel.uiState.state)

            viewModel.getNoteDetail()
            advanceUntilIdle()
            assertEquals(deleteNoteDummy.id, viewModel.uiState.id)
            assertEquals(deleteNoteDummy.title, viewModel.uiState.title)

            viewModel.events.test {
                viewModel.onAction(DetailNoteAction.ShowDialogDeleteConfirmation)
                viewModel.onAction(DetailNoteAction.Delete)
                val event = awaitItem()
                assertEquals(DetailNoteEvent.DeleteSuccessful, event)
            }
        }
    }

    @Test
    fun `When delete note failed then DeleteFailed event is sent`() {
        runTest {
            val deleteNoteDummy = DummyData.getNotes().first()

            viewModel.setNoteId(deleteNoteDummy.id ?: 0)

            viewModel.setNoteId(deleteNoteDummy.id ?: 0)
            assertEquals(NoteState.Reading, viewModel.uiState.state)

            viewModel.getNoteDetail()
            advanceUntilIdle()
            assertEquals(deleteNoteDummy.id, viewModel.uiState.id)
            assertEquals(deleteNoteDummy.title, viewModel.uiState.title)

            fakeRepository.throwError(true)
            viewModel.events.test {
                viewModel.onAction(DetailNoteAction.ShowDialogDeleteConfirmation)
                viewModel.onAction(DetailNoteAction.Delete)
                val event = awaitItem()
                assertEquals(DetailNoteEvent.DeleteFailed, event)
            }
        }
    }

    @Test
    fun `When save a new note success then SaveSuccessful event is sent`() {
        runTest {
            val saveNoteDummy = Note(
                id = null,
                title = "Recipe",
                content = "1 cup flour, 2 tbsp sugar, 1 tsp baking powder...",
                banner = null,
                createdAt = 1679318400000L,
                updatedAt = 1679318400000L,
                isFavorite = false
            )
            viewModel.setNoteState(NoteState.CreatingNewNote)
            assertEquals(NoteState.CreatingNewNote, viewModel.uiState.state)

            viewModel.onAction(DetailNoteAction.TypingTitle(saveNoteDummy.title))
            assertEquals(saveNoteDummy.title, viewModel.uiState.title)

            viewModel.onAction(DetailNoteAction.TypingContent(saveNoteDummy.content))
            assertEquals(saveNoteDummy.content, viewModel.uiState.content)

            viewModel.events.test {
                viewModel.onAction(DetailNoteAction.Save)
                val event = awaitItem()
                assertEquals(DetailNoteEvent.SaveSuccessful, event)
            }
        }
    }

    @Test
    fun `When save a new note failed then SaveFailed event is sent`() {
        runTest {
            val saveNoteDummy = Note(
                id = null,
                title = "Recipe",
                content = "1 cup flour, 2 tbsp sugar, 1 tsp baking powder...",
                banner = null,
                createdAt = 1679318400000L,
                updatedAt = 1679318400000L,
                isFavorite = false
            )
            viewModel.setNoteState(NoteState.CreatingNewNote)
            assertEquals(NoteState.CreatingNewNote, viewModel.uiState.state)

            viewModel.onAction(DetailNoteAction.TypingTitle(saveNoteDummy.title))
            assertEquals(saveNoteDummy.title, viewModel.uiState.title)

            viewModel.onAction(DetailNoteAction.TypingContent(saveNoteDummy.content))
            assertEquals(saveNoteDummy.content, viewModel.uiState.content)

            fakeRepository.throwError(true)
            viewModel.events.test {
                viewModel.onAction(DetailNoteAction.Save)
                val event = awaitItem()
                assertEquals(DetailNoteEvent.SaveFailed, event)
            }
        }
    }

    @Test
    fun `When update note success then SaveSuccessful event is sent`() {
        runTest {
            val updateNoteDummy = DummyData.getNotes().first()

            viewModel.setNoteId(updateNoteDummy.id ?: 0)
            assertEquals(NoteState.Reading, viewModel.uiState.state)

            viewModel.getNoteDetail()
            advanceUntilIdle()

            viewModel.onAction(DetailNoteAction.Edit)
            assertEquals(NoteState.Editing, viewModel.uiState.state)

            viewModel.onAction(DetailNoteAction.TypingTitle("New title"))
            assertEquals("New title", viewModel.uiState.title)

            viewModel.onAction(DetailNoteAction.TypingContent("New Content"))
            assertEquals("New Content", viewModel.uiState.content)

            viewModel.events.test {
                viewModel.onAction(DetailNoteAction.Save)
                val event = awaitItem()
                assertEquals(DetailNoteEvent.SaveSuccessful, event)
                assertEquals("New title", viewModel.uiState.title)
                assertEquals("New Content", viewModel.uiState.content)
            }
        }
    }

    @Test
    fun `When update note failed then SaveFailed event is sent`() {
        runTest {
            val updateNoteDummy = DummyData.getNotes().first()

            viewModel.setNoteId(updateNoteDummy.id ?: 0)
            assertEquals(NoteState.Reading, viewModel.uiState.state)

            viewModel.getNoteDetail()
            advanceUntilIdle()

            viewModel.onAction(DetailNoteAction.Edit)
            assertEquals(NoteState.Editing, viewModel.uiState.state)

            viewModel.onAction(DetailNoteAction.TypingTitle("New title"))
            assertEquals("New title", viewModel.uiState.title)

            viewModel.onAction(DetailNoteAction.TypingContent("New Content"))
            assertEquals("New Content", viewModel.uiState.content)

            fakeRepository.throwError(true)
            viewModel.events.test {
                viewModel.onAction(DetailNoteAction.Save)
                val event = awaitItem()
                assertEquals(DetailNoteEvent.SaveFailed, event)
                assertEquals("New title", viewModel.uiState.title)
                assertEquals("New Content", viewModel.uiState.content)
            }
        }
    }
}