package com.rasyidin.notes_app.presentations.screens.notes

import androidx.compose.runtime.Stable
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.model.Note

@Stable
data class NoteState(
    val query: String = "",
    val notes: List<Note> = emptyList(),
    val menus: List<MenuToolbarUi> = emptyList()
)