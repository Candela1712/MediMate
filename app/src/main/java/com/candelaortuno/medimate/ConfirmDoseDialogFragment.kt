package com.candelaortuno.medimate

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatDialogFragment
import androidx.fragment.app.activityViewModels

class ConfirmDoseDialogFragment : AppCompatDialogFragment() {

    private val viewModel: DosisViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.dialog_confirm_dose, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val id = arguments?.getInt("id") ?: 0
        val name = arguments?.getString("name").orEmpty()
        val time = arguments?.getString("time").orEmpty()
        val dose = arguments?.getString("dose").orEmpty()

        view.findViewById<TextView>(R.id.tvConfirmTitle).text =
            getString(R.string.confirm_dose_title, name)
        view.findViewById<TextView>(R.id.tvConfirmDetails).text =
            getString(R.string.confirm_dose_details, time, dose)

        view.findViewById<View>(R.id.btnConfirmYes).setOnClickListener {
            viewModel.marcarPresa(id)
            dismiss()
        }
        view.findViewById<View>(R.id.btnConfirmNo).setOnClickListener { dismiss() }
    }

    override fun onStart() {
        super.onStart()
        dialog?.window?.apply {
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        }
    }

    companion object {
        fun newInstance(id: Int, name: String, time: String, dose: String) =
            ConfirmDoseDialogFragment().apply {
                arguments = Bundle().apply {
                    putInt("id", id)
                    putString("name", name)
                    putString("time", time)
                    putString("dose", dose)
                }
            }
    }
}