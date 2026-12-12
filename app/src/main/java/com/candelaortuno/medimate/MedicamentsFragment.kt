package com.candelaortuno.medimate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.candelaortuno.medimate.databinding.FragmentMedicamentsBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MedicamentsFragment : Fragment() {

    private var _binding: FragmentMedicamentsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MedicamentsViewModel by activityViewModels()
    private lateinit var adapter: MedicamentsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMedicamentsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MedicamentsAdapter(
            emptyList(),
            onModificar = { medicament ->
                val missatge = getString(R.string.meds_toast_modify, medicament.nom)
                Toast.makeText(requireContext(), missatge, Toast.LENGTH_SHORT).show()
            },
            onEliminar = { medicament ->
                confirmarEliminar(medicament)
            }
        )
        binding.rvMedicaments.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMedicaments.adapter = adapter

        restaurarFiltres()

        viewModel.medicaments.observe(viewLifecycleOwner) { llista ->
            adapter.actualitzarLlista(llista)
        }

        binding.etSearch.doAfterTextChanged { text ->
            viewModel.cercar(text.toString())
        }

        binding.chipGroupFilters.setOnCheckedStateChangeListener { _, checkedIds ->
            val motiu = when (checkedIds.firstOrNull()) {
                R.id.chipHeadache -> getString(R.string.meds_filter_headache)
                R.id.chipPain -> getString(R.string.meds_filter_pain)
                R.id.chipStomach -> getString(R.string.meds_filter_stomach)
                R.id.chipFever -> getString(R.string.meds_filter_fever)
                else -> null
            }
            viewModel.filtrarPerMotiu(motiu)
        }

        binding.btnAddMed.setOnClickListener {
            Toast.makeText(requireContext(), R.string.meds_toast_add, Toast.LENGTH_SHORT).show()
        }
    }

    private fun restaurarFiltres() {
        binding.etSearch.setText(viewModel.textCerca)
        val chipId = when (viewModel.motiuSeleccionat) {
            getString(R.string.meds_filter_headache) -> R.id.chipHeadache
            getString(R.string.meds_filter_pain) -> R.id.chipPain
            getString(R.string.meds_filter_stomach) -> R.id.chipStomach
            getString(R.string.meds_filter_fever) -> R.id.chipFever
            else -> R.id.chipAll
        }
        binding.chipGroupFilters.check(chipId)
    }

    private fun confirmarEliminar(medicament: Medicament) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(getString(R.string.meds_delete_title, medicament.nom))
            .setMessage(R.string.meds_delete_message)
            .setPositiveButton(R.string.meds_delete_yes) { _, _ ->
                viewModel.eliminar(medicament)
                val missatge = getString(R.string.meds_toast_deleted, medicament.nom)
                Toast.makeText(requireContext(), missatge, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.meds_delete_no, null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}