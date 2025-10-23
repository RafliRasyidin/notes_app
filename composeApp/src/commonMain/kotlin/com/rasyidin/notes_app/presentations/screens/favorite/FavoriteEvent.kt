package com.rasyidin.notes_app.presentations.screens.favorite

sealed interface FavoriteEvent {
    object SuccessUnfavorite : FavoriteEvent
    object FailedUnfavorite : FavoriteEvent
    object Idle : FavoriteEvent
}