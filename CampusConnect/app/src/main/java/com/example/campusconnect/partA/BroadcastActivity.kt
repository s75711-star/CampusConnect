package com.example.campusconnect.partA

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.campusconnect.databinding.ActivityBroadcastBinding

class BroadcastActivity : AppCompatActivity() {

    companion object {
        const val ACTION_PING = "com.example.campusconnect.LAB_PING"
    }

    private lateinit var binding: ActivityBroadcastBinding
    private var pingCount = 0

    private val airplaneReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val on = intent.getBooleanExtra("state", false)
            val msg = if (on) "Airplane mode ON" else "Airplane mode OFF"
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            binding.tvAirplane.text = msg
        }
    }

    private val pingReceiverA = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            binding.tvPing.text = "Receiver A got ping #${intent.getIntExtra("n", 0)}"
        }
    }

    private val pingReceiverB = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            Log.d("LAB", "Receiver B also got ping #${intent.getIntExtra("n", 0)}")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBroadcastBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnPing.setOnClickListener {
            val ping = Intent(ACTION_PING)
                .setPackage(packageName)
                .putExtra("n", ++pingCount)
            sendBroadcast(ping)
        }
    }

    override fun onStart() {
        super.onStart()
        val flag = ContextCompat.RECEIVER_NOT_EXPORTED
        ContextCompat.registerReceiver(
            this, airplaneReceiver,
            IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED), flag
        )
        ContextCompat.registerReceiver(
            this, pingReceiverA,
            IntentFilter(ACTION_PING), flag
        )
        ContextCompat.registerReceiver(
            this, pingReceiverB,
            IntentFilter(ACTION_PING), flag
        )
    }

    override fun onStop() {
        super.onStop()
        unregisterReceiver(airplaneReceiver)
        unregisterReceiver(pingReceiverA)
        unregisterReceiver(pingReceiverB)
    }
}