package com.example.campusconnect.partD

import android.Manifest
import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.telephony.SmsManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.campusconnect.databinding.ActivitySmsBinding

class SmsActivity : AppCompatActivity() {

    companion object {
        const val ACTION_SMS_SENT = "com.example.campusconnect.SMS_SENT"
    }

    private lateinit var binding: ActivitySmsBinding
    private var partsLeft = 0

    private val sentReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val result = when (resultCode) {
                RESULT_OK -> "Part sent"
                SmsManager.RESULT_ERROR_GENERIC_FAILURE -> "Generic failure"
                SmsManager.RESULT_ERROR_NO_SERVICE -> "No service"
                SmsManager.RESULT_ERROR_NULL_PDU -> "Null PDU"
                SmsManager.RESULT_ERROR_RADIO_OFF -> "Radio off"
                else -> "Unknown error"
            }
            binding.tvStatus.text = "$result (parts remaining: ${--partsLeft})"
        }
    }

    private val askSms =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) sendDirect()
            else {
                binding.tvStatus.text = "Permission denied. Opening SMS app instead."
                openSmsApp()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySmsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnApp.setOnClickListener { openSmsApp() }

        binding.btnCount.setOnClickListener {
            val text = binding.etMessage.text.toString()
            val count = smsManager().divideMessage(text).size
            binding.tvStatus.text = "Text will be sent in $count part(s)"
        }

        binding.btnDirect.setOnClickListener {
            val granted = ContextCompat.checkSelfPermission(
                this, Manifest.permission.SEND_SMS
            ) == PackageManager.PERMISSION_GRANTED
            if (granted) sendDirect()
            else askSms.launch(Manifest.permission.SEND_SMS)
        }
    }

    @Suppress("DEPRECATION")
    private fun smsManager(): SmsManager =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) getSystemService(SmsManager::class.java)
        else SmsManager.getDefault()

    private fun openSmsApp() {
        val number = binding.etNumber.text.toString().trim()
        val text = binding.etMessage.text.toString()
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$number")).apply {
            putExtra("sms_body", text)
        }
        startActivity(intent)
    }

    @SuppressLint("MissingPermission")
    private fun sendDirect() {
        val number = binding.etNumber.text.toString().trim()
        val text = binding.etMessage.text.toString()
        if (number.isEmpty() || text.isBlank()) {
            binding.tvStatus.text = "Enter a number and a message"
            return
        }

        val sms = smsManager()
        val parts = sms.divideMessage(text)
        val sentIntent = PendingIntent.getBroadcast(
            this, 0, Intent(ACTION_SMS_SENT).setPackage(packageName),
            PendingIntent.FLAG_IMMUTABLE
        )
        val sentIntents = ArrayList<PendingIntent>(parts.map { sentIntent })
        partsLeft = parts.size
        sms.sendMultipartTextMessage(number, null, parts, sentIntents, null)
        binding.tvStatus.text = "Sending ${parts.size} part(s)..."
    }

    override fun onStart() {
        super.onStart()
        ContextCompat.registerReceiver(
            this, sentReceiver,
            IntentFilter(ACTION_SMS_SENT),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onStop() {
        super.onStop()
        unregisterReceiver(sentReceiver)
    }
}