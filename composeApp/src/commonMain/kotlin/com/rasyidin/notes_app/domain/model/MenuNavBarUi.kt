package com.rasyidin.notes_app.domain.model

import androidx.compose.runtime.Stable
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.ic_explore_filled
import notes_app.composeapp.generated.resources.ic_explore_outlined
import org.jetbrains.compose.resources.DrawableResource

@Stable
data class MenuNavBarUi(
    val id: String = "",
    val name: String = "",
    val icon: DrawableResource = Res.drawable.ic_explore_outlined,
    val iconSelected: DrawableResource = Res.drawable.ic_explore_filled
)
