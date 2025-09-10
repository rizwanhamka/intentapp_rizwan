package com.example.intentapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            // Menggunakan ID 'btn_to_second_activity' dari XML
            btnToSecondActivity.setOnClickListener {
                // Variabel lokal untuk menyimpan nilai dari EditText
                val username = edtName.text.toString()
                val email = edtEmail.text.toString()
                val phone = edtPhone.text.toString()
                val password = edtPassword.text.toString()

                // Validasi input
                if (username.isNotBlank() && email.isNotBlank() && phone.isNotBlank() && password.isNotBlank()) {
                    val greetingMessage = "Welcome $username\nYour email $email has been activated\nYour phone $phone has been registered"

                    val intentToHome = Intent(this@MainActivity, HomepageActivity::class.java)
                    intentToHome.putExtra(HomepageActivity.EXTRA_GREETING, greetingMessage)
                    startActivity(intentToHome)
                } else {
                    Toast.makeText(this@MainActivity, "All fields are required", Toast.LENGTH_SHORT).show()
                }
            }

            // Menggunakan ID 'btn_login' dari XML
            btnLogin.setOnClickListener {
                val intentToLogin = Intent(this@MainActivity, LoginActivity::class.java)
                startActivity(intentToLogin)
            }
        }
    }
}