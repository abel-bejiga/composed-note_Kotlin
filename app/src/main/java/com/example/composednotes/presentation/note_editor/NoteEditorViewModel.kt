package com.example.composednotes.presentation.note_editor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composednotes.domain.model.Note
import com.example.composednotes.domain.repository.NotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NoteEditorViewModel(
    private val notesRepository: NotesRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(NoteEditorUiState())
    val uiState: StateFlow<NoteEditorUiState> = _uiState.asStateFlow()

    fun resetState() {
        _uiState.value = NoteEditorUiState()
    }
    fun onTitleChange(newTitle: String){
        _uiState.update { currentState ->
            currentState.copy(
                title = newTitle,
                errorMessage = null
            )
        }
    }

    fun onDescriptionChange(newDescription: String){
        _uiState.update { currentState ->
            currentState.copy(
                description = newDescription,
                errorMessage = null
            )
        }
    }

    fun onContentChange(newContent: String) {
        _uiState.update { currentState ->
            currentState.copy(
                content = newContent,
                errorMessage = null
            )
        }
    }

    fun onPinnedChange() {
        _uiState.update { currentState ->
            currentState.copy(
                isPinned = !currentState.isPinned
            )
        }
    }

    fun loadNote(id: Long) {
        viewModelScope.launch {
            try {
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoading = true,
                        errorMessage = null
                    )
                }

                val note = notesRepository.getNoteById(id)
                if (note == null) {
                    _uiState.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            errorMessage = "Note Not found"
                        )
                    }
                    return@launch
                }

                _uiState.update { currentState ->
                    currentState.copy(
                        id = note.id,
                        title = note.title,
                        description = note.description,
                        content = note.content,
                        isPinned = note.isPinned,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            } catch (error: Exception) {
                _uiState.update { noteEditor ->
                    noteEditor.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Error loading note id: $id"
                    )
                }
            }
        }
    }

    fun saveNote() {
        viewModelScope.launch {
            val currentState = _uiState.value

            if (currentState.title.isBlank()) {
                _uiState.update { state ->
                    state.copy(
                        errorMessage = "Title cannot be Empty"
                    )
                }
                return@launch
            }

            try {
                _uiState.update { state ->
                    state.copy(
                        isSaving = true,
                        errorMessage = null
                    )
                }

                val newNote = Note(
                    id = currentState.id,
                    title = currentState.title,
                    description = currentState.description,
                    content = currentState.content,
                    isPinned = currentState.isPinned
                )

                if(currentState.id == 0L) {
                    notesRepository.addNote(newNote)
                } else {
                    notesRepository.updateNote(newNote)
                }

                _uiState.update { state ->
                    state.copy(
                        isSaving = false,
                        isSaved = true,
                        errorMessage = null
                    )
                }

            } catch (error: Exception) {
                _uiState.update { state ->
                    state.copy(
                        isSaved = false,
                        isSaving = false,
                        errorMessage = error.message ?: "Failed to save Note"
                    )
                }
            }

        }

    }
}