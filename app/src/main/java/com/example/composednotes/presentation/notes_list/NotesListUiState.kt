package com.example.composednotes.presentation.notes_list

import com.example.composednotes.domain.model.Note

//This file represents the state of the notes list screen.
data class NotesListUiState (
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)