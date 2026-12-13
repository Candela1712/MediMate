package com.candelaortuno.medimate

import android.content.Context
import com.google.android.material.dialog.MaterialAlertDialogBuilder

fun mostrarDialegEliminar(context: Context, medicament: Medicament, onConfirmat: () -> Unit) {
    MaterialAlertDialogBuilder(context)
        .setTitle(context.getString(R.string.meds_delete_title, medicament.nom))
        .setMessage(R.string.meds_delete_message)
        .setPositiveButton(R.string.meds_delete_yes) { _, _ -> onConfirmat() }
        .setNegativeButton(R.string.meds_delete_no, null)
        .show()
}