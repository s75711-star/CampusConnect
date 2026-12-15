package com.example.campusconnect.partD

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.campusconnect.databinding.ActivityPhoneBinding

class PhoneActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPhoneBinding
    private var pendingNumber: String? = null

    private val askCall =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            val number = pendingNumber ?: return@registerForActivityResult
            if (granted) {
                placeCall(number)
            } else {
                binding.tvStatus.text = "Permission denied. Opening the dialer instead."
                openDialer(number)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPhoneBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val hasTelephony = packageManager.hasSystemFeature(PackageManager.FEATURE_TELEPHONY)
        if (!hasTelephony) binding.tvStatus.text = "This device has no telephony hardware"

        binding.btnDial.setOnClickListener {
            validNumber()?.let { openDialer(it) }
        }

        binding.btnCall.setOnClickListener {
            val number = validNumber() ?: return@setOnClickListener
            pendingNumber = number
            val granted = ContextCompat.checkSelfPermission(
                this, Manifest.permission.CALL_PHONE
            ) == PackageManager.PERMISSION_GRANTED
            when {
                granted -> placeCall(number)
                shouldShowRequestPermissionRationale(Manifest.permission.CALL_PHONE) ->
                    AlertDialog.Builder(this)
                        .setTitle("Why we need this")
                        .setMessage("Calling directly saves you a tap. You can also use Dial.")
                        .setPositiveButton("Continue") { _, _ -> askCall.launch(Manifest.permission.CALL_PHONE) }
                        .setNegativeButton("Use Dial") { _, _ -> openDialer(number) }
                        .show()

                else -> askCall.launch(Manifest.permission.CALL_PHONE)
            }
        }
    }

    private fun validNumber(): String? {
        val cleaned = binding.etNumber.text.toString().replace(" ", "").replace("-", "")
        return if (cleaned.matches(Regex("""^\+?[0-9]{7,15}$"""))) cleaned
        else {
            binding.etNumber.error = "Enter digits only, e.g. +60123456789"
            null
        }
    }

    private fun openDialer(number: String) =
        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))

    @SuppressLint("MissingPermission")
    private fun placeCall(number: String) =
        startActivity(Intent(Intent.ACTION_CALL, Uri.parse("tel:$number")))
}