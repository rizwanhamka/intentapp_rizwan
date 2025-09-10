package com.example.intentapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityHomepageBinding

class HomepageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomepageBinding

    companion object {
        const val EXTRA_GREETING = "extra_greeting"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomepageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data string dari intent
        val receivedMessage = intent.getStringExtra(EXTRA_GREETING) ?: "Welcome!"

        binding.apply {
            // Menggunakan ID 'txt_name' dari XML untuk menampilkan pesan
            txtName.text = receivedMessage
        }
    }
}