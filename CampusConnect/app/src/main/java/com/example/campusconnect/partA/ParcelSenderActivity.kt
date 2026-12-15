package com.example.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import android.os.Parcel
import androidx.appcompat.app.AppCompatActivity
import com.example.campusconnect.databinding.ActivityParcelSenderBinding

class ParcelSenderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityParcelSenderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityParcelSenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnParcel.setOnClickListener {
            val i = Intent(this, StudentDetailActivity::class.java)
            i.putExtra(StudentDetailActivity.EXTRA_STUDENT, Student("Aina", "S12345", 3.65))
            startActivity(i)
        }

        binding.btnId.setOnClickListener {
            val i = Intent(this, StudentDetailActivity::class.java)
            i.putExtra(StudentDetailActivity.EXTRA_ID, 2)
            startActivity(i)
        }

        binding.btnBench.setOnClickListener { binding.tvResult.text = benchmark() }

        binding.btnTooBig.setOnClickListener {
            val i = Intent(this, StudentDetailActivity::class.java)
            i.putExtra("blob", ByteArray(2 * 1024 * 1024))
            startActivity(i)
        }
    }

    private fun benchmark(): String {
        val p = Student("Aina", "S12345", 3.65)
        val s = StudentS("Aina", "S12345", 3.65)

        fun timeMs(write: (Parcel) -> Unit): Long {
            val t0 = System.nanoTime()
            repeat(5000) {
                val parcel = Parcel.obtain()
                write(parcel)
                parcel.recycle()
            }
            return (System.nanoTime() - t0) / 1_000_000
        }

        timeMs { it.writeParcelable(p, 0) }
        timeMs { it.writeSerializable(s) }
        val parcelMs = timeMs { it.writeParcelable(p, 0) }
        val serialMs = timeMs { it.writeSerializable(s) }

        return "Parcelable: $parcelMs ms\nSerializable: $serialMs ms (5000 writes)"
    }
}