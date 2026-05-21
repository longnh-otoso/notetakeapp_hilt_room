package com.example.notetakeapp.di

import android.app.Application
import com.example.notetakeapp.room.NoteDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideNoteDatabase(application: Application): NoteDatabase {
        return NoteDatabase.getDatabase(application)
    }



    // xung cap cho doi tuong dao
    @Provides
    @Singleton
    fun provideNoteDao(noteDatabase: NoteDatabase) = noteDatabase.noteDao()


}