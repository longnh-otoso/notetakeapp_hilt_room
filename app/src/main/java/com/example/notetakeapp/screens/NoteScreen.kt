package com.example.notetakeapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.notetakeapp.room.Note
import com.example.notetakeapp.viewmodel.NoteViewModel
import kotlin.collections.emptyList


@Composable
fun NoteScreen(viewModel: NoteViewModel = hiltViewModel()) {
    val notes by viewModel.allNotes.collectAsState(initial = emptyList())

    var tittle by remember { mutableStateOf("") }

    var content by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(value = tittle,
            onValueChange = { tittle = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(value = content,
            onValueChange = { content = it },
            label = { Text("Note Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.insertNote(
                Note(
                    id = 0,
                    title = tittle,
                    content = content,
                    timestamp = System.currentTimeMillis()
                )
            )

            tittle = ""
            content = ""
        } , modifier = Modifier.fillMaxWidth()
        ){
            Text("Add Note")
        }
        Spacer(modifier = Modifier.height(16.dp))

        //Display All Ntes in DB

        LazyColumn(modifier = Modifier.fillMaxWidth()){
            items(notes){ note ->
                NoteItem(note = note)
            }
        }


    }


}
