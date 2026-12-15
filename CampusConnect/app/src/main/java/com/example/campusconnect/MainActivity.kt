package com.example.campusconnect

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityMainBinding
import com.example.campusconnect.partA.BroadcastActivity
import com.example.campusconnect.partA.ExplicitSenderActivity
import com.example.campusconnect.partA.FragmentLabActivity
import com.example.campusconnect.partA.ImplicitActivity
import com.example.campusconnect.partA.ParcelSenderActivity
import com.example.campusconnect.partA.ResultApiActivity
import com.example.campusconnect.partB.BoundServiceActivity
import com.example.campusconnect.partB.MessengerClientActivity
import com.example.campusconnect.partC.RetrofitActivity
import com.example.campusconnect.partC.ShortRangeActivity
import com.example.campusconnect.partC.WebSocketActivity
import com.example.campusconnect.partD.PhoneActivity
import com.example.campusconnect.partD.SmsActivity
import com.example.campusconnect.partE.DialogActivity
import com.example.campusconnect.partE.NotificationActivity
import com.example.campusconnect.partE.ToastSnackbarActivity
import com.google.android.material.button.MaterialButton

data class Lab(val code: String, val title: String, val slide: String, val target: Class<*>)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val labs = listOf(
        Lab("A1", "Explicit Intent", "5.2", ExplicitSenderActivity::class.java),
        Lab("A2", "Implicit Intent", "5.2", ImplicitActivity::class.java),
        Lab("A3", "Parcelable and size limit", "5.3", ParcelSenderActivity::class.java),
        Lab("A4", "Activity Result API", "5.4", ResultApiActivity::class.java),
        Lab("A5", "Fragments and ViewModel", "5.5", FragmentLabActivity::class.java),
        Lab("A6", "Broadcast", "5.6", BroadcastActivity::class.java),
        Lab("B1", "Bound Service", "5.8", BoundServiceActivity::class.java),
        Lab("B2", "Messenger IPC", "5.9", MessengerClientActivity::class.java),
        Lab("C1", "REST with Retrofit", "5.10", RetrofitActivity::class.java),
        Lab("C2", "WebSocket", "5.11", WebSocketActivity::class.java),
        Lab("C3", "Short-range radios", "5.12-5.13", ShortRangeActivity::class.java),
        Lab("D1", "Phone calls", "5.14", PhoneActivity::class.java),
        Lab("D2", "SMS", "5.15", SmsActivity::class.java),
        Lab("E1", "Toast and Snackbar", "5.16", ToastSnackbarActivity::class.java),
        Lab("E2", "Dialogs", "5.17", DialogActivity::class.java),
        Lab("E3", "Notification", "5.18", NotificationActivity::class.java)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "CampusConnect Labs"

        labs.forEach { lab ->
            val button = MaterialButton(this).apply {
                text = "${lab.code}  ${lab.title}  (slide ${lab.slide})"
                isAllCaps = false
                setOnClickListener {
                    startActivity(Intent(this@MainActivity, lab.target))
                }
            }
            binding.labList.addView(button)
        }
    }
}