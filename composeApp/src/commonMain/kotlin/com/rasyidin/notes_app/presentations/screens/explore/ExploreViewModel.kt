package com.rasyidin.notes_app.presentations.screens.explore

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.rasyidin.notes_app.domain.model.MenuExploreUi
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_info
import notes_app.composeapp.generated.resources.ic_logout
import notes_app.composeapp.generated.resources.ic_profile
import notes_app.composeapp.generated.resources.ic_setting

class ExploreViewModel : ViewModel() {

    var uiState by mutableStateOf(ExploreState())
        private set

    init {
        uiState = uiState.copy(
            options = menus
        )
    }

    companion object {
        private val menus = listOf(
            MenuExploreUi(
                name = "My Account",
                icon = Res.drawable.ic_profile,
                showChevron = true,
                id = "0"
            ),
            MenuExploreUi(
                name = "Setting",
                icon = Res.drawable.ic_setting,
                showChevron = true,
                id = "1"
            ),
            MenuExploreUi(
                name = "About Me",
                icon = Res.drawable.ic_info,
                showChevron = false,
                id = "2"
            ),
            MenuExploreUi(
                name = "Logout",
                icon = Res.drawable.ic_logout,
                showChevron = false,
                id = "3"
            ),
        )
    }
}