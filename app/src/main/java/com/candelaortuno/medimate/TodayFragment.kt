package com.candelaortuno.medimate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.candelaortuno.medimate.databinding.FragmentTodayBinding

class TodayFragment : Fragment() {

    private var _binding: FragmentTodayBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DosisViewModel by activityViewModels()
    private lateinit var adapter: DosiAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodayBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = DosiAdapter(emptyList()) { dosi ->
            ConfirmDoseDialogFragment
                .newInstance(dosi.id, dosi.nom, dosi.hora, dosi.detall)
                .show(parentFragmentManager, "confirm_dose")
        }
        binding.rvDoses.layoutManager = LinearLayoutManager(requireContext())
        binding.rvDoses.adapter = adapter

        val chipId = when (viewModel.filtrePres) {
            false -> R.id.chipPending
            true -> R.id.chipTaken
            null -> R.id.chipAll
        }
        binding.chipGroupFilter.check(chipId)

        viewModel.doses.observe(viewLifecycleOwner) { llista ->
            adapter.actualitzarLlista(llista)
            binding.tvEmptyState.visibility = if (llista.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            val filtre = when (checkedIds.firstOrNull()) {
                R.id.chipPending -> false
                R.id.chipTaken -> true
                else -> null
            }
            viewModel.filtrar(filtre)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}