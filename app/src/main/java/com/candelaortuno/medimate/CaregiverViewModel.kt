package com.candelaortuno.medimate

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CaregiverViewModel : ViewModel() {

    private val _dies = MutableLiveData<List<DiaCuidador>>(
        listOf(
            DiaCuidador("Dimecres 14", true, false),
            DiaCuidador("Dijous 15", true, false),
            DiaCuidador("Divendres 16", false, false),
            DiaCuidador("Dissabte 17", true, false),
            DiaCuidador("Diumenge 18", true, false),
            DiaCuidador("Dilluns 19", true, false),
            DiaCuidador("Dimarts 20 · avui", false, true)
        )
    )
    val dies: LiveData<List<DiaCuidador>> = _dies
}