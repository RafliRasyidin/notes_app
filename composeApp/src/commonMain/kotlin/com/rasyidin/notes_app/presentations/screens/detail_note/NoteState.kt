package com.rasyidin.notes_app.presentations.screens.detail_note

sealed interface NoteState {
    object Editing : NoteState
    object Idle : NoteState
    object Saved : NoteState
    object CreatingNewNote : NoteState
    object Reading : NoteState
}