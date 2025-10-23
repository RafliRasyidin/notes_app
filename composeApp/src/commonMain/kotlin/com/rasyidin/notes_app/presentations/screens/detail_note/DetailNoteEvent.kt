package com.rasyidin.notes_app.presentations.screens.detail_note

sealed interface DetailNoteEvent {
    object SaveSuccessful : DetailNoteEvent
    object SaveFailed : DetailNoteEvent
    object DeleteSuccessful : DetailNoteEvent
    object DeleteFailed : DetailNoteEvent
    object Idle : DetailNoteEvent
}