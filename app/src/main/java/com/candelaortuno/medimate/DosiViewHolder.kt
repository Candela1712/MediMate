package com.candelaortuno.medimate

import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.candelaortuno.medimate.databinding.ItemDoseBinding

class DosiViewHolder(private val binding: ItemDoseBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(dosi: Dosi, onPrendre: (Dosi) -> Unit) {
        val context = binding.root.context
        binding.tvDoseTime.text = dosi.hora
        binding.tvMedName.text = dosi.nom
        binding.tvMedDetail.text = dosi.detall

        if (dosi.pres) {
            binding.tvStatusBadge.setText(R.string.status_taken)
            binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_taken)
            binding.tvStatusBadge.setTextColor(ContextCompat.getColor(context, R.color.medimate_primary))
            binding.btnTake.visibility = View.GONE
        } else {
            binding.tvStatusBadge.setText(R.string.status_pending)
            binding.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_pending)
            binding.tvStatusBadge.setTextColor(ContextCompat.getColor(context, R.color.medimate_warning))
            binding.btnTake.visibility = View.VISIBLE
            binding.btnTake.contentDescription = context.getString(R.string.today_take_description, dosi.nom)
        }

        binding.btnTake.setOnClickListener { onPrendre(dosi) }
    }
}