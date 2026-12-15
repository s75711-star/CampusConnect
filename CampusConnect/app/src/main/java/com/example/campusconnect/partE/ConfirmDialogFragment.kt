package com.example.campusconnect.partE

import android.app.Dialog
import android.os.Bundle
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class ConfirmDialogFragment : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog =
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Submit lab report?")
            .setMessage("You cannot edit it after submitting.")
            .setNegativeButton("Not yet", null)
            .setPositiveButton("Submit") { _, _ ->
                parentFragmentManager.setFragmentResult("confirm_request", bundleOf("answer" to true))
            }
            .create()
}