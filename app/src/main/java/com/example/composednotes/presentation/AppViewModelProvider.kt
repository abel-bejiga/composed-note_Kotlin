package com.example.composednotes.presentation

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.composednotes.ComposedNotesApplication
import com.example.composednotes.presentation.note_editor.NoteEditorViewModel
import com.example.composednotes.presentation.notes_list.NotesListViewModel

object AppViewModelProvider {

    val Factory: ViewModelProvider.Factory = viewModelFactory {
        initializer {
            NotesListViewModel(
                notesRepository = composedNotesApplication().appContainer.notesRepository
            )
        }

        initializer {
            NoteEditorViewModel(
                notesRepository = composedNotesApplication().appContainer.notesRepository
            )
        }
    }
}

fun CreationExtras.composedNotesApplication(): ComposedNotesApplication {
    return this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ComposedNotesApplication
}