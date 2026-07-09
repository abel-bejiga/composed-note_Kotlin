package com.example.composednotes.data.repository

import com.example.composednotes.core.time.ClockProvider
import com.example.composednotes.data.local.NoteDao
import com.example.composednotes.data.mapper.toNote
import com.example.composednotes.data.mapper.toNoteEntity
import com.example.composednotes.domain.model.Note
import com.example.composednotes.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


//NotesRepositoryImpl implements the repository contract.
class NotesRepositoryImpl(
    private val noteDao: NoteDao,
    private val clockProvider: ClockProvider
): NotesRepository {
    override fun getAllNotes(): Flow<List<Note>> {
        return noteDao.getNotes().map { noteEntities ->
            noteEntities.map {  it.toNote() }
        }
    }

    override suspend fun getNoteById(id: Long): Note? {
        return noteDao.getNoteById(id)?.toNote()
    }

    override suspend fun addNote(note: Note): Long {
        val currentTime = clockProvider.currentTimeMillis()
        val newNote = note.copy(
            createdAt = currentTime,
            updatedAt = currentTime
        )
        return noteDao.insertNote(newNote.toNoteEntity())
    }

    override suspend fun updateNote(note: Note) {
        val currentTime = clockProvider.currentTimeMillis()
        val updatedNote = note.copy(
            updatedAt = currentTime
        )

        return noteDao.updateNote(updatedNote.toNoteEntity())
    }

    override suspend fun deleteNote(id: Long) {
        noteDao.deleteNote(id)
    }

    override suspend fun pinUnpinNote(id: Long) {
        val noteEntity = noteDao.getNoteById(id) ?: return
        val updatedNote = noteEntity.toNote().copy(
            isPinned = !noteEntity.isPinned,
            updatedAt = clockProvider.currentTimeMillis()
        )
    }

    override suspend fun deleteAllNotes() {
        noteDao.clearNotes()
    }

}