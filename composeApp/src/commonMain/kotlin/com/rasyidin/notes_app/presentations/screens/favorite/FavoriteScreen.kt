package com.rasyidin.notes_app.presentations.screens.favorite

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.model.ToastAction
import com.rasyidin.notes_app.domain.model.ToastType
import com.rasyidin.notes_app.presentations.components.CardNote
import com.rasyidin.notes_app.presentations.components.EmptyStateComponent
import com.rasyidin.notes_app.presentations.components.IconButtonSwipeToActionComponent
import com.rasyidin.notes_app.presentations.components.ToolbarComponent
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_star_filled
import notes_app.composeapp.generated.resources.ic_star_outlined
import notes_app.composeapp.generated.resources.ic_trash
import notes_app.composeapp.generated.resources.img_empty_state
import org.jetbrains.compose.resources.vectorResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FavoriteScreen(
    onNoteClick: (String) -> Unit,
    onMenuClick: (MenuToolbarUi) -> Unit,
    viewModel: FavoriteViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val events by viewModel.events.collectAsStateWithLifecycle(initialValue = FavoriteEvent.Idle)
    LaunchedEffect(events) {
        when (events) {
            FavoriteEvent.FailedUnfavorite -> ToastAction.show(
                message = "Failed remove favorite",
                toastType = ToastType.Failed
            )
            FavoriteEvent.Idle -> Unit
            FavoriteEvent.SuccessUnfavorite -> ToastAction.show(
                message = "Success remove favorite",
                toastType = ToastType.Success
            )
        }
    }
    FavoriteScreenContent(
        uiState = uiState,
        onMenuClick = onMenuClick,
        onNoteClick = onNoteClick,
        onUnfavoriteNote = { id ->
            viewModel.onAction(FavoriteAction.Unfavorite(id))
        }
    )
}

@Composable
private fun FavoriteScreenContent(
    uiState: FavoriteState,
    onMenuClick: (MenuToolbarUi) -> Unit,
    onNoteClick: (String) -> Unit,
    onUnfavoriteNote: (Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NyatetColor.backgroundColor100)
            .padding(horizontal = 16.dp)
    ) {
        ToolbarComponent(
            title = "Favorite",
            menus = uiState.menusToolbar,
            onMenuClick = onMenuClick
        )
        Spacer(Modifier.height(16.dp))
        if (uiState.notes.isEmpty()) {
            EmptyStateComponent(
                title = "Your Favorite Notes Will Appear Here",
                description = "Get started by add a new favorite note",
                image = Res.drawable.img_empty_state,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(uiState.notes, { it.id.toString() }) { note ->
                    val newNote by rememberUpdatedState(note)
                    val swipeToAction = rememberSwipeToDismissBoxState(
                        confirmValueChange = { swipeToDismiss ->
                            if (swipeToDismiss == SwipeToDismissBoxValue.EndToStart) onUnfavoriteNote(note.id ?: 0)
                            swipeToDismiss != SwipeToDismissBoxValue.StartToEnd
                        }
                    )
                    SwipeToDismissBox(
                        state = swipeToAction,
                        backgroundContent = {
                            when (swipeToAction.dismissDirection) {
                                SwipeToDismissBoxValue.StartToEnd -> Unit
                                SwipeToDismissBoxValue.EndToStart -> {
                                    IconButtonSwipeToActionComponent(
                                        alignment = Alignment.CenterEnd,
                                        icon = if (note.isFavorite) {
                                            vectorResource(Res.drawable.ic_star_filled)
                                        } else {
                                            vectorResource(Res.drawable.ic_star_outlined)
                                        },
                                        tintIcon = NyatetColor.mainColor100
                                    )
                                }
                                SwipeToDismissBoxValue.Settled -> Unit
                            }
                        },
                        content = {
                            CardNote(
                                identifier = newNote.id.toString(),
                                title = newNote.title,
                                content = newNote.content,
                                banner = newNote.banner.orEmpty(),
                                onClick = onNoteClick,
                                modifier = Modifier.animateItem()
                            )
                        }
                    )

                }
            }
        }
    }
}