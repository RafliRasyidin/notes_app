package com.rasyidin.notes_app.presentations.screens.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.repository.NoteRepository
import com.rasyidin.notes_app.domain.utils.Result
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_setting

class FavoriteViewModel(
    private val repository: NoteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FavoriteState())
    val uiState = _uiState.asStateFlow()

    private val _events: Channel<FavoriteEvent> = Channel()
    val events = _events.receiveAsFlow()

    init {
        _uiState.update { it.copy(menusToolbar = menusToolbar) }
        getNotes()
    }

    fun onAction(action: FavoriteAction) {
        when (action) {
            is FavoriteAction.Unfavorite -> unfavorite(action.id)
        }
    }

    private fun getNotes() {
        viewModelScope.launch {
            repository.getFavorites("").collect { notes ->
                _uiState.update { state -> state.copy(notes = notes) }
            }
        }
    }

    private fun unfavorite(id: Int) {
        viewModelScope.launch {
            val result = repository.unfavorite(id)
            when (result) {
                is Result.Failure -> _events.send(FavoriteEvent.FailedUnfavorite)
                is Result.Success -> _events.send(FavoriteEvent.SuccessUnfavorite)
            }
        }
    }

    companion object {
        private val menusToolbar = listOf(
            MenuToolbarUi(
                id = "2",
                name = "Setting",
                icon = Res.drawable.ic_setting,
                showBackgroundIcon = true
            ),
        )
    }
}