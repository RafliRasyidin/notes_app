package com.rasyidin.notes_app.utils

import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.img_card_note_1
import notes_app.composeapp.generated.resources.img_card_note_2
import notes_app.composeapp.generated.resources.img_card_note_3
import notes_app.composeapp.generated.resources.img_card_note_4
import org.jetbrains.compose.resources.DrawableResource

fun getCardNotePlaceholder(): DrawableResource {
    val list = listOf(
        Res.drawable.img_card_note_1,
        Res.drawable.img_card_note_2,
        Res.drawable.img_card_note_3,
        Res.drawable.img_card_note_4,
    )
    return list.random()
}