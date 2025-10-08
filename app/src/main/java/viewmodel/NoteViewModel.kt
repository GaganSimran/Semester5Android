package com.example.weektwoassignment.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.weektwoassignment.model.Note

class NoteViewModel : ViewModel() {

    private val _allNotes = MutableLiveData<List<Note>>(emptyList())
    val allNotes: LiveData<List<Note>> = _allNotes

    fun insert(note: Note) {
        val updatedList = _allNotes.value?.toMutableList() ?: mutableListOf()
        updatedList.add(note)
        _allNotes.value = updatedList

        fun delete(note: Note) {
            val updatedList = _allNotes.value?.toMutableList() ?: mutableListOf()
            updatedList.remove(note)
            _allNotes.value = updatedList
        }

        fun clearNotes() {
            _allNotes.value = emptyList()
        }
    }}
