package com.candelaortuno.medimate

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.candelaortuno.medimate.databinding.ItemMedicamentBinding

class MedicamentsAdapter(
    private var medicaments: List<Medicament>,
    private val onModificar: (Medicament) -> Unit,
    private val onEliminar: (Medicament) -> Unit
) : RecyclerView.Adapter<MedicamentViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicamentViewHolder {
        val binding = ItemMedicamentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MedicamentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MedicamentViewHolder, position: Int) {
        holder.bind(medicaments[position], onModificar, onEliminar)
    }

    override fun getItemCount(): Int = medicaments.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualitzarLlista(novaLlista: List<Medicament>) {
        medicaments = novaLlista
        notifyDataSetChanged()
    }
}