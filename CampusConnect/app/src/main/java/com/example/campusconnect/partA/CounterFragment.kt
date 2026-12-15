package com.example.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.campusconnect.R

class CounterFragment : Fragment(R.layout.fragment_counter) {
    private val shared: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<Button>(R.id.btnPlus).setOnClickListener {
            shared.increment()
        }
    }
}