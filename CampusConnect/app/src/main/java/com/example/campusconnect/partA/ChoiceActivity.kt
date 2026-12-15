package com.example.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityChoiceBinding

class ChoiceActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CHOICE = "extra_choice"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val b = ActivityChoiceBinding.inflate(layoutInflater)
        setContentView(b.root)
        b.btnA.setOnClickListener { reply("Option A") }
        b.btnB.setOnClickListener { reply("Option B") }
    }

    private fun reply(choice: String) {
        setResult(RESULT_OK, Intent().putExtra(EXTRA_CHOICE, choice))
        finish()
    }
}