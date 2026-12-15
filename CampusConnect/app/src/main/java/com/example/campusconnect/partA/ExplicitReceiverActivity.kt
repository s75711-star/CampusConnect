package com.example.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityExplicitReceiverBinding

class ExplicitReceiverActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_YEAR = "extra_year"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityExplicitReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_NAME) ?: "(no name)"
        val year = intent.getIntExtra(EXTRA_YEAR, 0)
        binding.tvGreeting.text = "Hello, $name (year $year)"

        binding.btnClose.setOnClickListener { finish() }
    }
}