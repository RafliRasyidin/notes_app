package com.rasyidin.notes_app.data.local.mapper

import com.rasyidin.notes_app.data.local.entities.NoteEntity
import com.rasyidin.notes_app.domain.model.Note

fun Note.toEntityForUpdate(): NoteEntity {
    return NoteEntity(
        id = id,
        title = title,
        content = content,
        createdAt = createdAt,
        updatedAt = updatedAt,
        isFavorite = if (isFavorite) 1 else 0,
        banner = banner
    )
}

fun Note.toEntityForInsert(): NoteEntity {
    return NoteEntity(
        title = title,
        content = content,
        createdAt = createdAt,
        updatedAt = updatedAt,
        isFavorite = if (isFavorite) 1 else 0,
        banner = banner
    )
}

fun NoteEntity.toNote(): Note {
    return Note(
        id = id,
        title = title,
        content = content,
        createdAt = createdAt,
        updatedAt = updatedAt,
        isFavorite = isFavorite == 1,
        banner = banner
    )
}