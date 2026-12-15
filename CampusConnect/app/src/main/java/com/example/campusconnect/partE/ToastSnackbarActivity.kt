package com.example.campusconnect.partE

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityToastSnackbarBinding
import com.google.android.material.snackbar.Snackbar

class ToastSnackbarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityToastSnackbarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityToastSnackbarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnToast.setOnClickListener {
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
        }

        binding.btnToastLater.setOnClickListener {
            binding.root.postDelayed({
                Toast.makeText(applicationContext, "Delayed toast", Toast.LENGTH_LONG).show()
            }, 5000)
        }

        binding.btnDelete.setOnClickListener {
            binding.tvTask.visibility = View.GONE
            binding.btnDelete.isEnabled = false
            Snackbar.make(binding.root, "Task deleted", Snackbar.LENGTH_LONG)
                .setAnchorView(binding.fabAdd)
                .setAction("UNDO") {
                    binding.tvTask.visibility = View.VISIBLE
                    binding.btnDelete.isEnabled = true
                }
                .show()
        }

        binding.fabAdd.setOnClickListener {
            Snackbar.make(binding.root, "Add pressed", Snackbar.LENGTH_SHORT)
                .setAnchorView(binding.fabAdd).show()
        }
    }
}