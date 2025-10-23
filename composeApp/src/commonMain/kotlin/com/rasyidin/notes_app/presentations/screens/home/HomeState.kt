package com.rasyidin.notes_app.presentations.screens.home

import androidx.compose.runtime.Stable
import com.rasyidin.notes_app.domain.model.MenuNavBarUi

@Stable
data class HomeState(
    val selectedMenu: String = NOTES_MENU,
    val menus: List<MenuNavBarUi> = emptyList(),
) {
    companion object {
        const val NOTES_MENU = "0"
        const val FAVORITES_MENU = "1"
        const val ADD_MENU = "2"
        const val EXPLORE_MENU = "3"
    }
}
