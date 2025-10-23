package com.rasyidin.notes_app.domain.model

data class Note(
    val id: Int? = null,
    val title: String = "",
    val content: String = "",
    val banner: String? = null,
    val createdAt: Long = 0,
    val updatedAt: Long = 0,
    val isFavorite: Boolean = false,
)
