package com.rasyidin.notes_app.presentations.screens.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.domain.utils.Result
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_notification
import notes_app.composeapp.generated.resources.ic_setting
import kotlin.time.Duration.Companion.seconds

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class NotesViewModel(
    private val noteRepository: NoteRepository
) : ViewModel() {

    private val query = MutableStateFlow("")
    private val notes = query
        .debounce(0.5.seconds)
        .flatMapLatest { query ->
            noteRepository.getNotes(query)
        }

    var uiState: StateFlow<NoteState> = combine(query, notes) { query, notes ->
        NoteState(
            query = query,
            notes = notes,
            menus = menusToolbar
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5.seconds),
        initialValue = NoteState()
    )

    private val _event: Channel<NoteEvent> = Channel()
    val event = _event.receiveAsFlow()


    fun onAction(action: NoteAction) {
        when (action) {
            is NoteAction.AddFavorite -> {
                viewModelScope.launch {
                    val result = noteRepository.addFavorite(action.id)
                    when (result) {
                        is Result.Failure -> _event.send(NoteEvent.FailedAddFavorite)
                        is Result.Success -> _event.send(NoteEvent.SuccessAddFavorite)
                    }
                }
            }

            is NoteAction.SearchNotes -> {
                query.update { action.query }
            }

            is NoteAction.Unfavorite -> {
                viewModelScope.launch {
                    val result = noteRepository.unfavorite(action.id)
                    when (result) {
                        is Result.Failure -> _event.send(NoteEvent.FailedUnfavorite)
                        is Result.Success -> _event.send(NoteEvent.SuccessUnfavorite)
                    }
                }
            }

            is NoteAction.Delete -> {
                viewModelScope.launch {
                    val result = noteRepository.deleteNote(action.id)
                    when (result) {
                        is Result.Failure -> _event.send(NoteEvent.FailedDeleteNote)
                        is Result.Success -> _event.send(NoteEvent.SuccessDeleteNote)
                    }
                }
            }
        }
    }

    companion object {
        private val menusToolbar = listOf(
            MenuToolbarUi(
                id = "1",
                name = "Notification",
                icon = Res.drawable.ic_notification,
                showBackgroundIcon = true
            ),
            MenuToolbarUi(
                id = "2",
                name = "Setting",
                icon = Res.drawable.ic_setting,
                showBackgroundIcon = true
            ),
        )
    }
}