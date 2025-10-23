package com.rasyidin.notes_app.presentations.screens.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.rasyidin.notes_app.domain.model.MenuNavBarUi
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.presentations.components.BottomNavBarComponent
import com.rasyidin.notes_app.presentations.screens.explore.ExploreScreen
import com.rasyidin.notes_app.presentations.screens.favorite.FavoriteScreen
import com.rasyidin.notes_app.presentations.screens.notes.NotesScreen
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onAddMenuClick: () -> Unit,
    onMenuNotesClick: (MenuToolbarUi) -> Unit,
    onNoteClick: (String) -> Unit,
) {
    HomeScreenContent(
        state = viewModel.state,
        onMenuNotesClick = onMenuNotesClick,
        onNoteClick = onNoteClick,
        onNavBarMenuClick = { navBarMenu ->
            if (navBarMenu.id == HomeState.ADD_MENU) {
                onAddMenuClick()
                return@HomeScreenContent
            }
            viewModel.onAction(HomeAction.SelectMenu(navBarMenu.id))
        }
    )
}

@Composable
private fun HomeScreenContent(
    state: HomeState,
    onMenuNotesClick: (MenuToolbarUi) -> Unit,
    onNoteClick: (String) -> Unit,
    onNavBarMenuClick: (MenuNavBarUi) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .background(NyatetColor.backgroundColor100)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            AnimatedContent(
                state.selectedMenu,
                modifier = Modifier.weight(1F)
            ) { selectedMenuId ->
                when (selectedMenuId) {
                    HomeState.NOTES_MENU -> NotesScreen(
                        onMenuClick = onMenuNotesClick,
                        onNoteClick = onNoteClick,
                    )
                    HomeState.ADD_MENU -> NotesScreen(
                        onMenuClick = onMenuNotesClick,
                        onNoteClick = onNoteClick,
                    )
                    HomeState.EXPLORE_MENU -> ExploreScreen()
                    HomeState.FAVORITES_MENU -> FavoriteScreen(
                        onNoteClick = onNoteClick,
                        onMenuClick = onMenuNotesClick
                    )
                }
            }
            BottomNavBarComponent(
                menus = state.menus,
                selectedMenuId = state.selectedMenu,
                onMenuClick = onNavBarMenuClick,
                modifier = Modifier.background(NyatetColor.whiteColor100)
            )
        }
    }
}