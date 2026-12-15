package com.example.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.example.campusconnect.databinding.ActivityStudentDetailBinding

class StudentDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_STUDENT = "extra_student"
        const val EXTRA_ID = "extra_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityStudentDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val student = IntentCompat.getParcelableExtra(intent, EXTRA_STUDENT, Student::class.java)
            ?: StudentRepository.find(intent.getIntExtra(EXTRA_ID, -1))

        binding.tvDetail.text = student?.let { "${it.name}\n${it.matric}\nCGPA ${it.cgpa}" }
            ?: "Student not found"
    }
}