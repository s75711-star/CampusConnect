package com.example.campusconnect.partB

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.os.Process
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityBoundServiceBinding

class BoundServiceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBoundServiceBinding
    private var service: CounterService? = null
    private var bound = false

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, binder: IBinder) {
            service = (binder as CounterService.LocalBinder).getService()
            bound = true
            binding.tvStatus.text = "Bound. service pid ${service?.pid()}, my pid ${Process.myPid()}"
        }

        override fun onServiceDisconnected(name: ComponentName) {
            service = null
            bound = false
            binding.tvStatus.text = "Disconnected"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBoundServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnNext.setOnClickListener {
            val s = service
            if (s != null) binding.tvNumber.text = "Number: ${s.nextNumber()}"
            else Toast.makeText(this, "Not bound yet", Toast.LENGTH_SHORT).show()
        }

        binding.btnStart.setOnClickListener {
            startService(Intent(this, CounterService::class.java))
        }

        binding.btnStop.setOnClickListener {
            stopService(Intent(this, CounterService::class.java))
        }

        binding.btnLoop.setOnClickListener {
            val s = service ?: return@setOnClickListener
            val t0 = System.nanoTime()
            repeat(1000) { s.nextNumber() }
            binding.tvNumber.text = "1000 local calls: ${(System.nanoTime() - t0) / 1000} microseconds"
        }
    }

    override fun onStart() {
        super.onStart()
        bindService(Intent(this, CounterService::class.java), connection, Context.BIND_AUTO_CREATE)
    }

    override fun onStop() {
        super.onStop()
        if (bound) {
            unbindService(connection)
            bound = false
        }
    }
}