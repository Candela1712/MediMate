package com.candelaortuno.medimate

import androidx.recyclerview.widget.RecyclerView
import com.candelaortuno.medimate.databinding.ItemMedicamentBinding

class MedicamentViewHolder(
    private val binding: ItemMedicamentBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(
        medicament: Medicament,
        onModificar: (Medicament) -> Unit,
        onEliminar: (Medicament) -> Unit
    ) {
        val context = binding.root.context
        val horari = if (medicament.aHoresFixes) {
            context.getString(R.string.med_when_fixed)
        } else {
            context.getString(R.string.med_when_as_needed)
        }

        binding.tvMedName.text = medicament.nom
        binding.tvReason.text = medicament.motiu
        binding.tvSchedule.text = horari
        binding.tvNote.text = medicament.notes
        binding.root.contentDescription = context.getString(
            R.string.meds_item_description,
            medicament.nom,
            medicament.motiu,
            horari
        )

        binding.root.setOnClickListener { onModificar(medicament) }
        binding.root.setOnLongClickListener {
            onEliminar(medicament)
            true
        }
    }
}