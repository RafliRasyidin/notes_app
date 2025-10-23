package com.rasyidin.notes_app.presentations.screens.notes

sealed interface NoteAction {
    data class SearchNotes(val query: String) : NoteAction
    data class AddFavorite(val id: Int) : NoteAction
    data class Unfavorite(val id: Int) : NoteAction
    data class Delete(val id: Int) : NoteAction
}