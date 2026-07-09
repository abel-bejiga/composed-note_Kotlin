package com.example.composednotes.data.local

import androidx.room.Database
import androidx.room.RoomDatabase


/*
NoteEntity = table definition
NoteDao = actions for the table
NotesDatabase = database holder that connects Room to your DAO
*/


//This connects Room to my entities and DAOs.
// This is the Room Database holder
@Database(
    entities = [NoteEntity::class], //Room, this database has a table based on NoteEntity.
    version = 1,
    exportSchema = false
)
abstract class NotesDatabase: RoomDatabase() {
    //    what is abstract class
//    This class is incomplete by itself.
//    Another class/system must provide the missing details.

    abstract fun noteDao(): NoteDao //Room, give me access to my NoteDao so I can run note database operations.
}