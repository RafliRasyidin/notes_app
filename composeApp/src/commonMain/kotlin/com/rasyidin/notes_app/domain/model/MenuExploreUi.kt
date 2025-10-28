package com.rasyidin.notes_app.domain.model

import androidx.compose.runtime.Stable
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_setting
import org.jetbrains.compose.resources.DrawableResource

@Stable
data class MenuExploreUi(
    val name: String = "",
    val icon: DrawableResource = Res.drawable.ic_setting,
    val showChevron: Boolean = false,
    val id: String = ""
)
