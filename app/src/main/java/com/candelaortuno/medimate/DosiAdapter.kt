package com.candelaortuno.medimate

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.candelaortuno.medimate.databinding.ItemDoseBinding

class DosiAdapter(
    private var doses: List<Dosi>,
    private val onPrendre: (Dosi) -> Unit
) : RecyclerView.Adapter<DosiViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DosiViewHolder {
        val binding = ItemDoseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DosiViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DosiViewHolder, position: Int) {
        holder.bind(doses[position], onPrendre)
    }

    override fun getItemCount(): Int = doses.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualitzarLlista(novaLlista: List<Dosi>) {
        doses = novaLlista
        notifyDataSetChanged()
    }
}