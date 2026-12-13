package com.candelaortuno.medimate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.candelaortuno.medimate.databinding.FragmentNewMedicationBinding
import com.google.android.material.textfield.TextInputLayout

class NewMedicationFragment : Fragment() {

    private var _binding: FragmentNewMedicationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MedicamentsViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNewMedicationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.canviarEstatEdicio(true)
        val medicament = viewModel.medicamentEnEdicio

        if (savedInstanceState == null) {
            viewModel.reiniciarFormulari()
            if (medicament != null) {
                omplirFormulari(medicament)
            }
        }

        if (medicament == null) {
            binding.tvTitle.setText(R.string.new_med_title)
            binding.btnDelete.visibility = View.GONE
        } else {
            binding.tvTitle.setText(R.string.edit_med_title)
        }

        viewModel.errorNomMed.observe(viewLifecycleOwner) { error ->
            mostrarError(binding.tilName, error)
        }
        viewModel.errorMotiu.observe(viewLifecycleOwner) { error ->
            mostrarError(binding.tilReason, error)
        }
        viewModel.desat.observe(viewLifecycleOwner) { desat ->
            if (desat) {
                viewModel.desatConsumit()
                val nom = binding.etName.text.toString().trim()
                val missatge = getString(R.string.meds_toast_saved, nom)
                Toast.makeText(requireContext(), missatge, Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            }
        }

        binding.etName.doAfterTextChanged { text ->
            viewModel.validarNomMedicament(text.toString())
        }
        binding.ddReason.setOnItemClickListener { _, _, _, _ ->
            viewModel.validarMotiu(binding.ddReason.text.toString())
        }

        binding.btnSave.setOnClickListener {
            viewModel.desar(
                binding.etName.text.toString(),
                binding.ddReason.text.toString(),
                binding.toggleWhen.checkedButtonId == R.id.btn_fixed,
                binding.etMax.text.toString(),
                binding.etNotes.text.toString()
            )
        }

        binding.btnDelete.setOnClickListener {
            if (medicament != null) {
                mostrarDialegEliminar(requireContext(), medicament) {
                    viewModel.eliminar(medicament)
                    val missatge = getString(R.string.meds_toast_deleted, medicament.nom)
                    Toast.makeText(requireContext(), missatge, Toast.LENGTH_SHORT).show()
                    parentFragmentManager.popBackStack()
                }
            }
        }

        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun omplirFormulari(medicament: Medicament) {
        binding.etName.setText(medicament.nom)
        binding.ddReason.setText(medicament.motiu, false)
        if (medicament.aHoresFixes) {
            binding.toggleWhen.check(R.id.btn_fixed)
        } else {
            binding.toggleWhen.check(R.id.btn_as_needed)
        }
        binding.etMax.setText(medicament.maxim)
        binding.etNotes.setText(medicament.notes)
    }

    private fun mostrarError(camp: TextInputLayout, error: Int?) {
        if (error == null) {
            camp.error = null
        } else {
            camp.error = getString(error)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        viewModel.canviarEstatEdicio(false)
        _binding = null
    }
}