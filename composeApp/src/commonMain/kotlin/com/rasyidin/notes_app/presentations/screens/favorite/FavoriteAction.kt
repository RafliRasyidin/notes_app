package com.rasyidin.notes_app.presentations.screens.favorite

sealed interface FavoriteAction {
    data class Unfavorite(val id: Int): FavoriteAction
}