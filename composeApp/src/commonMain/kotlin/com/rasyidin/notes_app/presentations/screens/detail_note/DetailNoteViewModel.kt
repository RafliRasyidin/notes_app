package com.rasyidin.notes_app.presentations.screens.detail_note

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.model.Note
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.domain.utils.Result
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_check
import notes_app.composeapp.generated.resources.ic_pencil_alt
import notes_app.composeapp.generated.resources.ic_trash
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class DetailNoteViewModel(
    private val repository: NoteRepository,
) : ViewModel() {

    var uiState by mutableStateOf(DetailNoteState())
        private set

    private val _events: Channel<DetailNoteEvent> = Channel()
    val events = _events.receiveAsFlow()

    fun onAction(action: DetailNoteAction) {
        when (action) {
            DetailNoteAction.Delete -> {
                if (uiState.showDialogDeleteConfirmation) {
                    deleteNote()
                    showDialogDeleteConfirmation(false)
                    return
                }
            }
            DetailNoteAction.Save -> {
                if (uiState.title.isNotEmpty() || uiState.content.isNotEmpty()) {
                    saveNote()
                }
            }
            DetailNoteAction.Edit -> setNoteState(NoteState.Editing)
            is DetailNoteAction.TypingTitle -> setTitle(action)
            is DetailNoteAction.TypingContent -> setContent(action)
            DetailNoteAction.HideDialogDeleteConfirmation -> {
                showDialogDeleteConfirmation(false)
            }
            DetailNoteAction.ShowDialogDeleteConfirmation -> {
                showDialogDeleteConfirmation(true)
            }
        }
    }

    fun setNoteId(id: Int) {
        println("Set Note Id: $id")
        uiState = uiState.copy(id = id)
        setNoteState(NoteState.Reading)
    }

    fun getNoteDetail() {
        println("Get Note Detail: ${uiState.id}")
        viewModelScope.launch {
            val note = repository.getNote(uiState.id ?: 0)
            uiState = uiState.copy(
                id = note.id,
                title = note.title,
                content = note.content,
                banner = note.banner,
            )
        }
    }

    fun setNoteState(state: NoteState) {
        uiState = uiState.copy(
            state = state,
            showBanner = state is NoteState.Idle || state is NoteState.Saved || state is NoteState.Reading
        )
        setMenusToolbar()
    }

    private fun saveNote() {
        viewModelScope.launch {
            val isCreatingANewNote = uiState.state == NoteState.CreatingNewNote
            val currentTimestamp = Clock.System.now().toEpochMilliseconds()
            var note = Note(
                title = uiState.title,
                content = uiState.content,
                banner = uiState.banner,
                updatedAt = currentTimestamp,
            )
            note = if (isCreatingANewNote){
                note.copy(
                    createdAt = currentTimestamp,
                    id = null
                )
            } else {
                note.copy(
                    id = uiState.id ?: 0,
                    updatedAt = currentTimestamp
                )
            }

            when (val result = repository.upsertNote(note)) {
                is Result.Failure -> _events.send(DetailNoteEvent.SaveFailed)
                is Result.Success -> {
                    uiState = uiState.copy(
                        id = result.data.toInt()
                    )
                    _events.send(DetailNoteEvent.SaveSuccessful)
                }
            }
        }
    }

    private fun deleteNote() {
        viewModelScope.launch {
            uiState.id?.let {
                val result = repository.deleteNote(it)
                when (result) {
                    is Result.Failure -> _events.send(DetailNoteEvent.DeleteFailed)
                    is Result.Success -> _events.send(DetailNoteEvent.DeleteSuccessful)
                }
            }
        }
    }

    private fun showDialogDeleteConfirmation(isShow: Boolean) {
        uiState = uiState.copy(
            showDialogDeleteConfirmation = isShow
        )
    }

    private fun setTitle(action: DetailNoteAction.TypingTitle) {
        val currentState = uiState.state
        if (currentState is NoteState.Reading) {
            setNoteState(NoteState.Editing)
        }
        uiState = uiState.copy(
            title = action.title
        )
    }

    private fun setContent(action: DetailNoteAction.TypingContent) {
        val currentState = uiState.state
        if (currentState is NoteState.Reading) {
            setNoteState(NoteState.Editing)
        }
        uiState = uiState.copy(
            content = action.content
        )
    }

    private fun setMenusToolbar() {
        when (uiState.state) {
            NoteState.CreatingNewNote, NoteState.Editing -> {
                uiState = uiState.copy(
                    menusToolbar = listOf(
                        MenuToolbarUi(
                            id = MENU_SAVE,
                            name = "Save",
                            icon = Res.drawable.ic_check
                        ),
                    )
                )
            }
            NoteState.Idle -> Unit
            NoteState.Reading -> {
                uiState = uiState.copy(
                    menusToolbar = listOf(
                        MenuToolbarUi(
                            id = MENU_DELETE,
                            name = "Delete",
                            icon = Res.drawable.ic_trash
                        ),
                        MenuToolbarUi(
                            id = MENU_EDIT,
                            name = "Edit",
                            icon = Res.drawable.ic_pencil_alt
                        ),
                    )
                )
            }
            NoteState.Saved -> Unit
        }
    }

    companion object {
        const val MENU_DELETE = "1"
        const val MENU_EDIT = "2"
        const val MENU_SAVE = "3"
    }
}