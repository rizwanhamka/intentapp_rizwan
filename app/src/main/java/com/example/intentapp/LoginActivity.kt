package com.example.intentapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            // Menggunakan ID 'btn_to_second_activity' dari XML
            btnToSecondActivity.setOnClickListener {
                val username = edtName.text.toString()
                val password = edtPassword.text.toString()

                // Validasi input
                if (username.isNotBlank() && password.isNotBlank()) {
                    val greetingMessage = "Welcome back, $username!"

                    val intentToHome = Intent(this@LoginActivity, HomepageActivity::class.java)
                    intentToHome.putExtra(HomepageActivity.EXTRA_GREETING, greetingMessage)
                    startActivity(intentToHome)
                } else {
                    Toast.makeText(this@LoginActivity, "Please enter username and password", Toast.LENGTH_SHORT).show()
                }
            }

            // Menggunakan ID 'btn_register' dari XML
            btnRegister.setOnClickListener {
                val intentToRegister = Intent(this@LoginActivity, MainActivity::class.java)
                startActivity(intentToRegister)
            }
        }
    }
}