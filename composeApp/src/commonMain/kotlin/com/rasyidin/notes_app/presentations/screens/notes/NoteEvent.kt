package com.rasyidin.notes_app.presentations.screens.notes

sealed interface NoteEvent {
    object SuccessAddFavorite : NoteEvent
    object FailedAddFavorite : NoteEvent
    object SuccessUnfavorite : NoteEvent
    object FailedUnfavorite : NoteEvent
    object Idle : NoteEvent
    object SuccessDeleteNote : NoteEvent
    object FailedDeleteNote : NoteEvent
}