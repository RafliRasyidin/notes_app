package com.rasyidin.notes_app.domain.model

import androidx.compose.runtime.Stable
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_arrow_left
import org.jetbrains.compose.resources.DrawableResource

@Stable
data class MenuToolbarUi(
    val id: String = "",
    val name: String = "",
    val icon: DrawableResource = Res.drawable.ic_arrow_left,
    val showBackgroundIcon: Boolean = false
)
