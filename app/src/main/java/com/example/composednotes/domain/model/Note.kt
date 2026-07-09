package com.example.composednotes.domain.model

/*
*** domain world: what a note means insite my app
It does not know about Room.
It does not know about SQL.
It does not know about Gemini.
It is just the clean Kotlin object.
*
* This is the model your ViewModel and UI will use later.
*/

data class Note (
    val id: Long = 0,
    val title: String = "",
    val description: String = "",
    val content: String  = "",
    val isPinned: Boolean = false,
    val createdAt: Long = 0,
    val updatedAt: Long = 0
)