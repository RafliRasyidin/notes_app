package com.rasyidin.notes_app.presentations.screens.detail_note

sealed interface DetailNoteAction {
    object Save : DetailNoteAction
    object Delete : DetailNoteAction
    object Edit : DetailNoteAction
    data class TypingTitle(val title: String) : DetailNoteAction
    data class TypingContent(val content: String) : DetailNoteAction
    object ShowDialogDeleteConfirmation : DetailNoteAction
    object HideDialogDeleteConfirmation : DetailNoteAction
}