package com.example.campusconnect.partE

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityNotificationTargetBinding

class NotificationTargetActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_MSG = "extra_msg"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityNotificationTargetBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val msg = intent.getStringExtra(EXTRA_MSG) ?: "Opened notification"
        binding.tvMessage.text = msg

        binding.btnDone.setOnClickListener { finish() }
    }
}