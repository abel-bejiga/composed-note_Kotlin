package com.example.composednotes.core.di //di -> dependency injection

import android.content.Context
import androidx.room.Room
import com.example.composednotes.core.time.ClockProvider
import com.example.composednotes.core.time.DeviceClockProvider
import com.example.composednotes.data.local.NoteDao
import com.example.composednotes.data.local.NotesDatabase
import com.example.composednotes.data.repository.NotesRepositoryImpl
import com.example.composednotes.domain.repository.NotesRepository

class AppContainer(private val context: Context) {

    val database: NotesDatabase = Room.databaseBuilder(
        context.applicationContext,
        NotesDatabase::class.java,
        "composed_notes_db"
    ).build()

    val noteDao: NoteDao = database.noteDao()
    val clockProvider: ClockProvider = DeviceClockProvider()
    val notesRepository: NotesRepository = NotesRepositoryImpl(
        noteDao = noteDao,
        clockProvider = clockProvider
    )
}