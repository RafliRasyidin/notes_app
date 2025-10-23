package com.rasyidin.notes_app.presentations.navigations

import kotlinx.serialization.Serializable

object Navigations {

    @Serializable
    object Splash

    @Serializable
    object Home {
        @Serializable object Notes
        @Serializable object Favorites
    }

    @Serializable
    data class NoteDetail(
        val id: Int? = null
    )

    @Serializable
    object Setting

    @Serializable
    object Notification
}

