package com.example.notetakeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notetakeapp.repository.NoteRepository
import com.example.notetakeapp.room.Note
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class NoteViewModel @Inject constructor(private val noteRepository: NoteRepository) : ViewModel() {

    val allNotes : Flow<List<Note>> = noteRepository.allNotesInDB

    fun insertNote(note: Note) = viewModelScope.launch {
        noteRepository.insertNote(note)

    }



}