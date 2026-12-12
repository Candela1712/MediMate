package com.candelaortuno.medimate

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MedicamentsViewModel : ViewModel() {

    private val tots = mutableListOf(
        Medicament(1, "Paracetamol", "Dolor", true, "Màx. 3 al dia, cada 8 hores", "1 comprimit"),
        Medicament(2, "Ibuprofèn", "Mal de cap", false, "Màx. 3 al dia", "Amb menjar"),
        Medicament(3, "Omeprazol", "Estómac", true, "Màx. 1 al dia", "En dejú"),
        Medicament(4, "Paracetamol", "Febre", false, "Màx. 4 al dia, cada 6 hores", "1 comprimit")
    )

    var textCerca = ""
        private set

    var motiuSeleccionat: String? = null
        private set

    private val _medicaments = MutableLiveData<List<Medicament>>()
    val medicaments: LiveData<List<Medicament>> = _medicaments

    init {
        aplicarFiltres()
    }

    fun cercar(text: String) {
        textCerca = text.trim()
        aplicarFiltres()
    }

    fun filtrarPerMotiu(motiu: String?) {
        motiuSeleccionat = motiu
        aplicarFiltres()
    }

    fun eliminar(medicament: Medicament) {
        tots.removeAll { it.id == medicament.id }
        aplicarFiltres()
    }

    private fun aplicarFiltres() {
        _medicaments.value = tots.filter { coincideix(it) }
    }

    private fun coincideix(medicament: Medicament): Boolean {
        val coincideixMotiu = motiuSeleccionat == null || medicament.motiu == motiuSeleccionat
        val coincideixText = medicament.nom.contains(textCerca, ignoreCase = true) ||
                medicament.motiu.contains(textCerca, ignoreCase = true)
        return coincideixMotiu && coincideixText
    }
}