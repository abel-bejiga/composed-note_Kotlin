package com.example.composednotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.composednotes.presentation.note_editor.NoteEditorScreen
import com.example.composednotes.presentation.notes_list.NotesListScreen
import com.example.composednotes.ui.theme.ComposedNotesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ComposedNotesTheme {
                ComposedNotesApp()
            }
        }
    }
}

private sealed interface Screen {
    data object NotesList : Screen
    data class NoteEditor(val noteId: Long?) : Screen
}

@Composable
private fun ComposedNotesApp() {
    var currentScreen by remember {
        mutableStateOf<Screen>(Screen.NotesList)
    }

    when (val screen = currentScreen) {
        Screen.NotesList -> {
            NotesListScreen(
                onAddNoteClick = {
                    currentScreen = Screen.NoteEditor(noteId = null)
                },
                onNoteClick = { noteId ->
                    currentScreen = Screen.NoteEditor(noteId = noteId)
                }
            )
        }

        is Screen.NoteEditor -> {
            NoteEditorScreen(
                noteId = screen.noteId,
                onBackClick = {
                    currentScreen = Screen.NotesList
                },
                onNoteSaved = {
                    currentScreen = Screen.NotesList
                }
            )
        }
    }
}