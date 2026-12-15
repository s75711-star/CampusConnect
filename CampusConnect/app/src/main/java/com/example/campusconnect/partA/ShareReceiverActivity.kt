package com.example.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityShareReceiverBinding

class ShareReceiverActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityShareReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val text = intent.getStringExtra(Intent.EXTRA_TEXT)?.take(500)
        binding.tvShared.text =
            if (intent.action == Intent.ACTION_SEND && !text.isNullOrBlank()) text
            else "Nothing valid to show"

        binding.btnDone.setOnClickListener { finish() }
    }
}