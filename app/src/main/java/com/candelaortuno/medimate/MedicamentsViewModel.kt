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

    var medicamentEnEdicio: Medicament? = null
        private set

    private val _medicaments = MutableLiveData<List<Medicament>>()
    val medicaments: LiveData<List<Medicament>> = _medicaments

    private val _editant = MutableLiveData(false)
    val editant: LiveData<Boolean> = _editant

    private val _errorNomMed = MutableLiveData<Int?>()
    val errorNomMed: LiveData<Int?> = _errorNomMed

    private val _errorMotiu = MutableLiveData<Int?>()
    val errorMotiu: LiveData<Int?> = _errorMotiu

    private val _desat = MutableLiveData<Boolean>()
    val desat: LiveData<Boolean> = _desat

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

    fun seleccionarPerEditar(medicament: Medicament?) {
        medicamentEnEdicio = medicament
    }

    fun canviarEstatEdicio(editant: Boolean) {
        _editant.value = editant
    }

    fun reiniciarFormulari() {
        _errorNomMed.value = null
        _errorMotiu.value = null
        _desat.value = false
    }

    fun validarNomMedicament(nom: String) {
        _errorNomMed.value = Validador.comprovarNomMedicament(nom)
    }

    fun validarMotiu(motiu: String) {
        _errorMotiu.value = Validador.comprovarMotiu(motiu)
    }

    fun desatConsumit() {
        _desat.value = false
    }

    fun desar(nom: String, motiu: String, aHoresFixes: Boolean, maxim: String, notes: String) {
        val resultatNom = Validador.comprovarNomMedicament(nom)
        val resultatMotiu = Validador.comprovarMotiu(motiu)
        _errorNomMed.value = resultatNom
        _errorMotiu.value = resultatMotiu
        if (resultatNom != null || resultatMotiu != null) return

        val enEdicio = medicamentEnEdicio
        if (enEdicio == null) {
            val nouId = (tots.maxOfOrNull { it.id } ?: 0) + 1
            tots.add(Medicament(nouId, nom.trim(), motiu, aHoresFixes, maxim.trim(), notes.trim()))
            textCerca = ""
            motiuSeleccionat = null
        } else {
            val posicio = tots.indexOfFirst { it.id == enEdicio.id }
            if (posicio >= 0) {
                tots[posicio] = enEdicio.copy(
                    nom = nom.trim(),
                    motiu = motiu,
                    aHoresFixes = aHoresFixes,
                    maxim = maxim.trim(),
                    notes = notes.trim()
                )
            }
        }
        aplicarFiltres()
        _desat.value = true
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