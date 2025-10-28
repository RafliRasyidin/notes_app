package com.rasyidin.notes_app.presentations.screens.explore

import androidx.compose.runtime.Stable
import com.rasyidin.notes_app.domain.model.MenuExploreUi

@Stable
data class ExploreState(
    val profilePicture: String = "",
    val name: String = "",
    val country: String = "",
    val isPremium: Boolean = false,
    val options: List<MenuExploreUi> = emptyList(),
)
