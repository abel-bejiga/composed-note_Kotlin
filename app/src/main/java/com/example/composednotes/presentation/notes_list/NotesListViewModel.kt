package com.example.composednotes.presentation.notes_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composednotes.domain.repository.NotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotesListViewModel (
    private val notesRepository: NotesRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(NotesListUiState())
    val uiState: StateFlow<NotesListUiState> = _uiState.asStateFlow()

    init {
        observeNotes()
    }

    private fun observeNotes() {
//            viewModelScope is a coroutine scope that belongs to the ViewModel.
        /*
        * means:
        Start an async task tied to this ViewModel.
        Run the delete operation without freezing the UI.
        * */
        viewModelScope.launch {
            notesRepository.getAllNotes()
                .onStart {
                    _uiState.update { currentState ->
                        currentState.copy(isLoading = true)
                    }
                }
                .catch { error ->
                    _uiState.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Something went Wrong!"
                        )
                    }
                }
                .collect { notes ->
                    _uiState.update { currentState ->
                        currentState.copy(
                            notes = notes,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    fun deleteNoteById(id: Long) {
        viewModelScope.launch {
            try {
                notesRepository.deleteNote(id)
            } catch (error: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        errorMessage = error.message ?: "Failed to Delete Note id: $id"
                    )
                }
            }
        }
    }

    fun pinUnpinNote(id: Long) {
        viewModelScope.launch {
            try {
                notesRepository.pinUnpinNote(id)
            } catch (error: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        errorMessage = error.message ?: "Failed to Update Note"
                    )
                }
            }
        }
    }

}