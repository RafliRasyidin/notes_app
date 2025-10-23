package com.rasyidin.notes_app.viewmodel

import app.cash.turbine.test
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.fake.FakeNotesRepository
import com.rasyidin.notes_app.presentations.screens.favorite.FavoriteAction
import com.rasyidin.notes_app.presentations.screens.favorite.FavoriteEvent
import com.rasyidin.notes_app.presentations.screens.favorite.FavoriteViewModel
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

@OptIn(ExperimentalCoroutinesApi::class)
class FavoriteViewModelTest : KoinTest {
    private val testDispatcher = StandardTestDispatcher()
    private val fakeRepository = FakeNotesRepository()
    private val viewModel: FavoriteViewModel by inject()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        val testModule = module {
            single<NoteRepository> { fakeRepository }
            factoryOf(::FavoriteViewModel)
        }
        fakeRepository.initializeData(DummyData.getFavoriteNotes())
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
    fun `When FavoriteActionUnfavorite triggered and success should remove the selected notes from list`() {
        val testData = DummyData.getFavoriteNotes()
        runTest {
            viewModel.uiState.test {
                awaitItem()
                awaitItem()

                viewModel.onAction(FavoriteAction.Unfavorite(testData.first().id ?: 0))

                val state = awaitItem()
                val removedNote = state.notes.find { it.id == testData.first().id }
                assertEquals(testData.size - 1, state.notes.size)
                assertEquals(null, removedNote)

                cancelAndConsumeRemainingEvents()
            }
        }
    }

    @Test
    fun `When FavoriteActionUnfavorite triggered and failed should return Error`() {
        runTest {
            val testData = DummyData.getFavoriteNotes()
            fakeRepository.throwError(true)
            viewModel.events.test {
                viewModel.onAction(FavoriteAction.Unfavorite(testData.first().id ?: 0))
                val event = awaitItem()
                val failedUnfavorite = event is FavoriteEvent.FailedUnfavorite
                assertEquals(true, failedUnfavorite)
                cancelAndConsumeRemainingEvents()
            }
        }
    }
}