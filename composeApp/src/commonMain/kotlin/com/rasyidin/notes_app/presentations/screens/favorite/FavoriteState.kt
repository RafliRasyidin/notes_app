package com.rasyidin.notes_app.presentations.screens.favorite

import androidx.compose.runtime.Stable
import com.rasyidin.notes_app.domain.model.MenuToolbarUi
import com.rasyidin.notes_app.domain.model.Note

@Stable
data class FavoriteState(
    val notes: List<Note> = emptyList(),
    val menusToolbar: List<MenuToolbarUi> = emptyList()
)
