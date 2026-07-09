package com.example.composednotes.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

//this is one of the parts of ROOM, DAO - this is the interface class that defines the commands/ methods used to manipulate (add, read, update, remove) data from the DB
// the DAO is shortly a DATABASE WORKER
@Dao
interface NoteDao { // Data Access Object

    @Query("SELECT *  FROM notes ORDER BY isPinned Desc, updatedAt DESC")
    fun getNotes(): Flow<List<NoteEntity>> //Flow = "keep watching this table and send me updates whenever it changes"

    @Query("SELECT * FROM notes WHERE id = :id") // Use the Kotlin function parameter named id inside the SQL query. (use id: Long)
    suspend fun getNoteById(id: Long): NoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE) // no need to use INSERT INTO notes VALUES(...), instead Rom will generate that insert SQL for us based on the NoteEntity Data class
    suspend fun insertNote(note: NoteEntity): Long //suspend function = can pause without blocking the thread

    @Update
    suspend fun updateNote(note: NoteEntity)

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNote(id: Long)

    @Query("DELETE FROM notes")
    suspend fun clearNotes()

}