package com.example.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.campusconnect.R

class HeaderFragment : Fragment(R.layout.fragment_header) {
    companion object {
        private const val ARG_TITLE = "arg_title"
        fun newInstance(title: String) = HeaderFragment().apply {
            arguments = bundleOf(ARG_TITLE to title)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<TextView>(R.id.tvHeader).text =
            requireArguments().getString(ARG_TITLE)
    }
}