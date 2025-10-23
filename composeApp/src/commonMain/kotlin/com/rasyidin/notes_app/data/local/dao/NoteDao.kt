package com.rasyidin.notes_app.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.rasyidin.notes_app.data.local.entities.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Query("""
        SELECT * 
        FROM notes 
        WHERE title LIKE :query OR content LIKE :query 
        ORDER BY updatedAt DESC
    """)
    fun getNotes(query: String): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNote(id: Int): NoteEntity

    @Upsert
    suspend fun upsert(noteEntity: NoteEntity): Long

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("""
        SELECT * 
        FROM notes 
        WHERE (title LIKE :query OR content LIKE :query) AND isFavorite = 1 
        ORDER BY updatedAt DESC
    """)
    fun getFavorites(query: String): Flow<List<NoteEntity>>

    @Query("""
        UPDATE notes
        SET isFavorite = 1, updatedAt = :updatedAt
        WHERE id = :id
    """)
    suspend fun addFavorite(id: Int, updatedAt: Long)

    @Query("""
        UPDATE notes
        SET isFavorite = 0, updatedAt = :updatedAt
        WHERE id = :id
    """)
    suspend fun unfavorite(id: Int, updatedAt: Long)
}