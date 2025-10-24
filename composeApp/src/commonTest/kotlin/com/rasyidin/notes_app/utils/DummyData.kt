package com.rasyidin.notes_app.utils

import com.rasyidin.notes_app.data.local.entities.NoteEntity
import com.rasyidin.notes_app.data.local.mapper.toEntityForUpdate
import com.rasyidin.notes_app.domain.model.Note

object DummyData {
    fun getNotes(): List<Note> {
        return listOf(
            Note(
                id = 1,
                title = "Meeting Prep",
                content = "Review Q3 projections and finalize presentation slides.",
                banner = null,
                createdAt = 1678886400000L, // Example timestamp
                updatedAt = 1678886400000L,
                isFavorite = false
            ),
            Note(
                id = 2,
                title = "Grocery List",
                content = "- Milk\n- Eggs\n- Bread\n- Apples",
                banner = "https://example.com/images/grocery_banner.png",
                createdAt = 1678972800000L,
                updatedAt = 1678972800000L,
                isFavorite = true
            ),
            Note(
                id = 3,
                title = "Book Ideas",
                content = "A sci-fi novel about AI discovering ancient ruins on Mars.",
                banner = null,
                createdAt = 1679059200000L,
                updatedAt = 1679145600000L, // Updated later
                isFavorite = false
            ),
            Note(
                id = 4,
                title = "Workout Plan",
                content = "Monday: Chest & Tris\nWednesday: Back & Bis\nFriday: Legs",
                banner = "https://example.com/images/workout.png",
                createdAt = 1679232000000L,
                updatedAt = 1679232000000L,
                isFavorite = true
            ),
            Note(
                id = 5,
                title = "Recipe: Pancakes",
                content = "1 cup flour, 2 tbsp sugar, 1 tsp baking powder...",
                banner = null,
                createdAt = 1679318400000L,
                updatedAt = 1679318400000L,
                isFavorite = false
            )
        )
    }

    fun getFavoriteNotes(): List<Note> {
        val favoriteNotes = getNotes().map { note ->
            note.copy(
                isFavorite = true
            )
        }
        return favoriteNotes
    }

    fun getNotesEntity(): List<NoteEntity> {
        return getNotes().map { it.toEntityForUpdate() }
    }

    fun getFavoriteNotesEntity(): List<NoteEntity> {
        return getFavoriteNotes().map { it.toEntityForUpdate() }
    }
}