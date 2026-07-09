package com.example.composednotes.domain.repository

import com.example.composednotes.domain.model.Note
import kotlinx.coroutines.flow.Flow

/*
* This is the contract.

Think of it like a menu at a restaurant.

The menu says:

You can order:
- get all notes
- add note
- update note
- delete note
- pin note
* */
interface NotesRepository {
    fun getAllNotes(): Flow<List<Note>>
    suspend fun getNoteById(id: Long): Note?
    suspend fun addNote(note: Note): Long
    suspend fun updateNote(note: Note)
    suspend fun deleteNote(id: Long)
    suspend fun pinUnpinNote(id: Long)
    suspend fun deleteAllNotes()
}