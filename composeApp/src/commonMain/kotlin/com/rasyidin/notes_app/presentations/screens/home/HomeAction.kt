package com.rasyidin.notes_app.presentations.screens.home

sealed interface HomeAction {
    data class SelectMenu(val id: String) : HomeAction
}