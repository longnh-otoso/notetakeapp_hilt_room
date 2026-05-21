package com.example.notetakeapp.repository

import com.example.notetakeapp.room.Note
import com.example.notetakeapp.room.NoteDAO
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepository @Inject constructor(private val noteDao: NoteDAO) {
    suspend fun insertNote(note: Note) {
        noteDao.insertNote(note)
    }

    val allNotesInDB: Flow<List<Note>> = noteDao.getAllNotes()
}