package com.rasyidin.notes_app.presentations.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.rasyidin.notes_app.domain.model.MenuNavBarUi
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_add_outlined
import notes_app.composeapp.generated.resources.ic_explore_filled
import notes_app.composeapp.generated.resources.ic_explore_outlined
import notes_app.composeapp.generated.resources.ic_home_filled
import notes_app.composeapp.generated.resources.ic_home_outlined
import notes_app.composeapp.generated.resources.ic_star_filled
import notes_app.composeapp.generated.resources.ic_star_outlined

class HomeViewModel: ViewModel() {

    var state by mutableStateOf(HomeState())
        private set

    init {
        state = state.copy(
            menus = menuNavBar,
            selectedMenu = HomeState.NOTES_MENU
        )
    }

    fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.SelectMenu -> {
                state = state.copy(selectedMenu = action.id)
            }
        }
    }

    companion object {
        private val menuNavBar = listOf(
            MenuNavBarUi(
                id = HomeState.NOTES_MENU,
                name = "Home",
                icon = Res.drawable.ic_home_outlined,
                iconSelected = Res.drawable.ic_home_filled
            ),
            MenuNavBarUi(
                id = HomeState.FAVORITES_MENU,
                name = "Favorite",
                icon = Res.drawable.ic_star_outlined,
                iconSelected = Res.drawable.ic_star_filled
            ),
            MenuNavBarUi(
                id = HomeState.ADD_MENU,
                name = "Add",
                icon = Res.drawable.ic_add_outlined,
                iconSelected = Res.drawable.ic_add_outlined
            ),
            MenuNavBarUi(
                id = HomeState.EXPLORE_MENU,
                name = "Explore",
                icon = Res.drawable.ic_explore_outlined,
                iconSelected = Res.drawable.ic_explore_filled
            ),
        )
    }
}