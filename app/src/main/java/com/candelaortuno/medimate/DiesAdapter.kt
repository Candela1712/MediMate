package com.candelaortuno.medimate

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.candelaortuno.medimate.databinding.ItemCaregiverDayBinding

class DiesAdapter(private var dies: List<DiaCuidador>) : RecyclerView.Adapter<DiaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiaViewHolder {
        val binding = ItemCaregiverDayBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DiaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DiaViewHolder, position: Int) {
        holder.bind(dies[position])
    }

    override fun getItemCount(): Int = dies.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualitzarLlista(novaLlista: List<DiaCuidador>) {
        dies = novaLlista
        notifyDataSetChanged()
    }
}