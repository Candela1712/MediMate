package com.candelaortuno.medimate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.candelaortuno.medimate.databinding.ActivityCaregiverBinding

class CaregiverFragment : Fragment() {

    private var _binding: ActivityCaregiverBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CaregiverViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ActivityCaregiverBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = DiesAdapter(emptyList())
        binding.rvDays.layoutManager = LinearLayoutManager(requireContext())
        binding.rvDays.adapter = adapter

        viewModel.dies.observe(viewLifecycleOwner) { llista ->
            adapter.actualitzarLlista(llista)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}