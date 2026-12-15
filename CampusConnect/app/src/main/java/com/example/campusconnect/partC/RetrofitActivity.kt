package com.example.campusconnect.partC

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campusconnect.databinding.ActivityRetrofitBinding
import com.google.gson.JsonParseException
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class RetrofitActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRetrofitBinding
    private val adapter = UserAdapter()
    private var lastAction: () -> Unit = { loadUsers() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRetrofitBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter

        binding.btnLoad.setOnClickListener {
            lastAction = { loadUsers() }
            lastAction()
        }
        binding.btnBad.setOnClickListener {
            lastAction = { loadMissingUser() }
            lastAction()
        }
        binding.btnRetry.setOnClickListener { lastAction() }
    }

    private fun loadUsers() = request { adapter.submit(ApiClient.userApi.getUsers()) }

    private fun loadMissingUser() = request { ApiClient.userApi.getUser(9999) }

    private fun request(block: suspend () -> Unit) {
        binding.progress.visibility = View.VISIBLE
        binding.tvError.visibility = View.GONE
        binding.btnRetry.visibility = View.GONE
        lifecycleScope.launch {
            try {
                block()
            } catch (e: HttpException) {
                showError("Server error ${e.code()}")
            } catch (e: IOException) {
                showError("No connection. Check your network and retry.")
            } catch (e: JsonParseException) {
                showError("The server sent unreadable data.")
            } finally {
                binding.progress.visibility = View.GONE
            }
        }
    }

    private fun showError(message: String) {
        binding.tvError.text = message
        binding.tvError.visibility = View.VISIBLE
        binding.btnRetry.visibility = View.VISIBLE
    }
}