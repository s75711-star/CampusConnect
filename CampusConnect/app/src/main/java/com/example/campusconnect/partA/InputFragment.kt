package com.example.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.campusconnect.R

class InputFragment : Fragment(R.layout.fragment_input) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val et = view.findViewById<EditText>(R.id.etNote)

        view.findViewById<Button>(R.id.btnSendNote).setOnClickListener {
            parentFragmentManager.setFragmentResult("note_request", bundleOf("note" to et.text.toString()))
        }
    }
}