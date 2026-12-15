package com.example.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.R
import com.example.campusconnect.databinding.ActivityFragmentLabBinding

class FragmentLabActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFragmentLabBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFragmentLabBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fcvHeader, HeaderFragment.newInstance("Fragment communication lab"))
                .commit()
        }
    }
}