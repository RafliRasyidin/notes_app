package com.rasyidin.notes_app.presentations.screens.detail_note

import androidx.compose.runtime.Stable
import com.rasyidin.notes_app.domain.model.MenuToolbarUi

@Stable
data class DetailNoteState(
    val id: Int? = null,
    val title: String = "",
    val content: String = "",
    val banner: String? = null,
    val state: NoteState = NoteState.Idle,
    val menusToolbar: List<MenuToolbarUi> = emptyList(),
    val showDialogDeleteConfirmation: Boolean = false,
    val showBanner: Boolean = false
)
