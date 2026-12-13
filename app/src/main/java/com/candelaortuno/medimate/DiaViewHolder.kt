package com.candelaortuno.medimate

import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.candelaortuno.medimate.databinding.ItemCaregiverDayBinding

class DiaViewHolder(private val binding: ItemCaregiverDayBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(dia: DiaCuidador) {
        val context = binding.root.context
        binding.tvDay.text = dia.nom
        binding.tvStatus.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0)

        if (dia.totPres) {
            binding.tvStatus.setText(R.string.status_all_taken)
            binding.tvStatus.setBackgroundResource(R.drawable.bg_badge_taken)
            binding.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.medimate_primary))
        } else if (dia.avui) {
            binding.tvStatus.setText(R.string.status_caregiver_pending)
            binding.tvStatus.setBackgroundResource(R.drawable.bg_badge_pending)
            binding.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.medimate_warning))
        } else {
            binding.tvStatus.setText(R.string.status_missed)
            binding.tvStatus.setBackgroundResource(R.drawable.bg_badge_missed)
            binding.tvStatus.setTextColor(ContextCompat.getColor(context, R.color.medimate_error))
            binding.tvStatus.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_close, 0, 0, 0)
        }
    }
}