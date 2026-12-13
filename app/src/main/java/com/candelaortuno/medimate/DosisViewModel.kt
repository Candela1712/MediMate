package com.candelaortuno.medimate

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class DosisViewModel : ViewModel() {

    private val totes = mutableListOf(
        Dosi(1, "08:00", "Paracetamol", "1 comprimit · pautat pel metge", true),
        Dosi(2, "14:00", "Ibuprofèn", "Amb menjar", false),
        Dosi(3, "21:00", "Omeprazol", "1 càpsula", false)
    )

    var filtrePres: Boolean? = false
        private set

    private val _doses = MutableLiveData<List<Dosi>>()
    val doses: LiveData<List<Dosi>> = _doses

    init {
        aplicarFiltre()
    }

    fun filtrar(pres: Boolean?) {
        filtrePres = pres
        aplicarFiltre()
    }

    fun marcarPresa(id: Int) {
        val posicio = totes.indexOfFirst { it.id == id }
        if (posicio >= 0) {
            totes[posicio] = totes[posicio].copy(pres = true)
        }
        aplicarFiltre()
    }

    private fun aplicarFiltre() {
        val filtre = filtrePres
        _doses.value = if (filtre == null) {
            totes.toList()
        } else {
            totes.filter { it.pres == filtre }
        }
    }
}