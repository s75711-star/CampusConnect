package com.example.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.campusconnect.R

class DisplayFragment : Fragment(R.layout.fragment_display) {
    private val shared: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val tvNote = view.findViewById<TextView>(R.id.tvNote)
        val tvCount = view.findViewById<TextView>(R.id.tvCount)

        parentFragmentManager.setFragmentResultListener("note_request", viewLifecycleOwner) { _, bundle ->
            tvNote.text = "Note: ${bundle.getString("note")}"
        }
        shared.count.observe(viewLifecycleOwner) { tvCount.text = "Count: $it" }
    }
}