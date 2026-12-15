package com.example.campusconnect.partE

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.R
import com.example.campusconnect.databinding.ActivityDialogBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.util.Calendar

class DialogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDialogBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDialogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportFragmentManager.setFragmentResultListener("confirm_request", this) { _, b ->
            binding.tvResult.text = "Submitted: ${b.getBoolean("answer")}"
        }

        // 1. Confirmation with up to three buttons
        binding.btnConfirm.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("Delete this record?")
                .setMessage("This cannot be undone.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete") { _, _ -> binding.tvResult.text = "Deleted" }
                .show()
        }

        // 2. Single choice (radio buttons)
        binding.btnSingle.setOnClickListener {
            val cities = arrayOf("Kuala Terengganu", "Kuala Lumpur", "Johor Bahru")
            var selected = 0
            MaterialAlertDialogBuilder(this)
                .setTitle("Choose a city")
                .setSingleChoiceItems(cities, selected) { _, which -> selected = which }
                .setNegativeButton("Cancel", null)
                .setPositiveButton("OK") { _, _ -> binding.tvResult.text = "City: ${cities[selected]}" }
                .show()
        }

        // 3. Multiple choice (checkboxes)
        binding.btnMulti.setOnClickListener {
            val subjects = arrayOf("Android", "Web", "AI")
            val checked = booleanArrayOf(true, false, false)
            MaterialAlertDialogBuilder(this)
                .setTitle("Interests")
                .setMultiChoiceItems(subjects, checked) { _, which, isChecked -> checked[which] = isChecked }
                .setPositiveButton("OK") { _, _ ->
                    binding.tvResult.text = subjects.filterIndexed { i, _ -> checked[i] }.joinToString()
                }
                .show()
        }

        // 4. Custom layout for input
        binding.btnInput.setOnClickListener {
            val view = layoutInflater.inflate(R.layout.dialog_input, null)
            val et = view.findViewById<EditText>(R.id.etInput)
            MaterialAlertDialogBuilder(this)
                .setTitle("Nickname")
                .setView(view)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save") { _, _ -> binding.tvResult.text = "Hello, ${et.text}" }
                .show()
        }

        // 5. Date picker. NOTE: the month is counted from 0 (January = 0).
        binding.btnDate.setOnClickListener {
            val c = Calendar.getInstance()
            DatePickerDialog(this, { _, y, m, d ->
                binding.tvResult.text = "Date: %04d-%02d-%02d".format(y, m + 1, d)
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
        }

        // 6. Time picker (24-hour)
        binding.btnTime.setOnClickListener {
            val c = Calendar.getInstance()
            TimePickerDialog(this, { _, h, min ->
                binding.tvResult.text = "Time: %02d:%02d".format(h, min)
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show()
        }

        // 7. DialogFragment: survives rotation
        binding.btnFragment.setOnClickListener {
            ConfirmDialogFragment().show(supportFragmentManager, "confirm")
        }
    }
}