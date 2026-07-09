package com.example.composednotes.presentation.note_editor

data class NoteEditorUiState(
    val id: Long = 0,
    val title: String = "",
    val description: String = "",
    val content: String = "",
    val isPinned: Boolean = false,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isGenerating: Boolean = false,
    val errorMessage: String? = null,
    val isSaved: Boolean = false
)