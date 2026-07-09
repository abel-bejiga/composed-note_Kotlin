package com.example.composednotes.data.mapper

import com.example.composednotes.data.local.NoteEntity
import com.example.composednotes.domain.model.Note

//Mapper converts database objects into app objects and app objects into database objects.
fun NoteEntity.toNote(): Note {
    return Note(
        id = id,
        title = title,
        description = description,
        content = content,
        isPinned = isPinned,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Note.toNoteEntity(): NoteEntity {
    return NoteEntity(
        id = id,
        title = title,
        description = description,
        content = content,
        isPinned = isPinned,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}