package com.rasyidin.notes_app.viewmodel

import com.rasyidin.notes_app.presentations.screens.home.HomeAction
import com.rasyidin.notes_app.presentations.screens.home.HomeState
import com.rasyidin.notes_app.presentations.screens.home.HomeViewModel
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
class HomeViewModelTest : KoinTest {

    private val testDispatcher = StandardTestDispatcher()
    private val viewModel: HomeViewModel by inject()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        val viewModelModule = module {
            factoryOf(::HomeViewModel)
        }
        startKoin {
            modules(viewModelModule)
        }
    }

    @AfterTest
    fun tearDown() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun `When HomeActionSelectMenu triggered selected menu id on uiState should be selected`() {
        runTest {
            viewModel.onAction(HomeAction.SelectMenu(HomeState.ADD_MENU))
            assertEquals(HomeState.ADD_MENU, viewModel.state.selectedMenu)
        }
    }
}