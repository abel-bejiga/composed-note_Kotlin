package com.example.composednotes.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey

/*
* This is the database version of Note class.
*
Room is a storage library that acts as an easy to use layer on top of SQLite (phones built-in database)
it has 3 main parts
* 1. Entities (Tables) - Plain data classes that define your individual database tables.
* 2. DAOs (commands) - DATA ACCESS OBJECTS - interfaces containing the specific methods used to read, add or remove data.
* 3. the Database holder - the main controller holder that connects your app to the saved storage.
* */

@Entity(tableName = "notes")
data class NoteEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String = "",
    val description: String = "",
    val content: String  = "",
    val isPinned: Boolean = false,
    val createdAt: Long = 0,
    val updatedAt: Long = 0
)