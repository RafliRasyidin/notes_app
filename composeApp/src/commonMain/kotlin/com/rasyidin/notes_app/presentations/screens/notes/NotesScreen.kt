package com.rasyidin.notes_app.presentations.screens.notes

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.model.Note
import com.rasyidin.notes_app.domain.model.ToastAction
import com.rasyidin.notes_app.domain.model.ToastType
import com.rasyidin.notes_app.presentations.components.*
import com.rasyidin.notes_app.presentations.themes.NyatetColor
import com.rasyidin.notes_app.presentations.themes.NyatetTypography
import notes_app.composeapp.generated.resources.*
import org.jetbrains.compose.resources.vectorResource
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.seconds

@Composable
fun NotesScreen(
    viewModel: NotesViewModel = koinViewModel(),
    onMenuClick: (MenuToolbarUi) -> Unit,
    onNoteClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val events by viewModel.event.collectAsStateWithLifecycle(NoteEvent.Idle)
    LaunchedEffect(events) {
        when (events) {
            NoteEvent.FailedAddFavorite -> ToastAction.show(
                message = "Failed add note to Favorite",
                toastType = ToastType.Failed
            )
            NoteEvent.FailedDeleteNote -> ToastAction.show(
                message = "Failed delete note",
                toastType = ToastType.Failed
            )
            NoteEvent.FailedUnfavorite -> ToastAction.show(
                message = "Failed remove note from Favorite",
                toastType = ToastType.Failed
            )
            NoteEvent.SuccessDeleteNote -> ToastAction.show(
                message = "Note Deleted",
                toastType = ToastType.Success,
                duration = 1.seconds
            )
            else -> Unit
        }
    }

    NotesScreenContent(
        state = uiState,
        onMenuClick = onMenuClick,
        onSearchTextChange = { newText ->
            viewModel.onAction(NoteAction.SearchNotes(newText))
        },
        onNoteClick = onNoteClick,
        modifier = modifier,
        swipeToFavorite = { note ->
            if (note.isFavorite) {
                viewModel.onAction(NoteAction.Unfavorite(note.id ?: 0))
            } else {
                viewModel.onAction(NoteAction.AddFavorite(note.id ?: 0))
            }
        },
        swipeToDelete = { note ->
            viewModel.onAction(NoteAction.Delete(note.id ?: 0))
        }
    )
}

@Composable
private fun NotesScreenContent(
    state: NoteState,
    onMenuClick: (MenuToolbarUi) -> Unit,
    onSearchTextChange: (String) -> Unit,
    onNoteClick: (String) -> Unit,
    swipeToFavorite: (Note) -> Unit,
    swipeToDelete: (Note) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NyatetColor.backgroundColor100)
            .padding(horizontal = 16.dp)
    ) {
        ToolbarComponent(
            title = "My Notes",
            showNavigationIcon = false,
            menus = state.menus,
            onMenuClick = onMenuClick
        )
        Spacer(Modifier.height(20.dp))
        TextBoxComponent(
            text = state.query,
            onTextChange = onSearchTextChange,
            hint = "Let's find your notes",
            imeAction = ImeAction.Search
        )
        Spacer(Modifier.height(20.dp))
        Text(
            text = "Recent",
            style = NyatetTypography.cardDesc01,
            color = NyatetColor.greyColor100
        )
        Spacer(Modifier.height(16.dp))
        AnimatedContent(state.notes) { notes ->
            when {
                notes.isEmpty() -> {
                    EmptyStateComponent(
                        title = "Your Notes Will Appear Here",
                        description = "Get started by creating a new note to capture your thoughts",
                        image = Res.drawable.img_empty_state,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        items(state.notes, key = { it.id ?: 0 }) { note ->
                            val newNote by rememberUpdatedState(note)
                            val swipeToActionState = rememberSwipeToDismissBoxState(
                                confirmValueChange = {
                                    if (it == SwipeToDismissBoxValue.StartToEnd) swipeToFavorite(newNote)
                                    if (it == SwipeToDismissBoxValue.EndToStart) swipeToDelete(newNote)
                                    it != SwipeToDismissBoxValue.StartToEnd
                                }
                            )
                            SwipeToDismissBox(
                                state = swipeToActionState,
                                modifier = Modifier.fillMaxSize(),
                                backgroundContent = {
                                    when (swipeToActionState.dismissDirection) {
                                        SwipeToDismissBoxValue.StartToEnd -> {
                                            IconButtonSwipeToActionComponent(
                                                alignment = Alignment.CenterStart,
                                                icon = if (note.isFavorite) {
                                                    vectorResource(Res.drawable.ic_star_filled)
                                                } else {
                                                    vectorResource(Res.drawable.ic_star_outlined)
                                                },
                                                tintIcon = NyatetColor.mainColor100
                                            )
                                        }
                                        SwipeToDismissBoxValue.EndToStart -> {
                                            IconButtonSwipeToActionComponent(
                                                alignment = Alignment.CenterEnd,
                                                icon = vectorResource(Res.drawable.ic_trash),
                                                tintIcon = NyatetColor.redColor
                                            )
                                        }
                                        SwipeToDismissBoxValue.Settled -> Unit
                                    }
                                },
                            ) {
                                CardNote(
                                    identifier = newNote.id.toString(),
                                    title = newNote.title,
                                    content = newNote.content,
                                    banner = newNote.banner.orEmpty(),
                                    onClick = onNoteClick,
                                    modifier = Modifier.animateItem(),
                                    isFavorite = newNote.isFavorite
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}