package com.example.welcomepage

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class WelcomeActivity : AppCompatActivity() {

    private lateinit var tvWelcomeMessage: TextView
    private lateinit var tvLoginTime: TextView
    private lateinit var btnLogout: Button
    private lateinit var btnProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        initViews()
        displayWelcomeMessage()
        displayLoginTime()
        setupClickListeners()
    }

    private fun initViews() {
        tvWelcomeMessage = findViewById(R.id.tvWelcomeMessage)
        tvLoginTime = findViewById(R.id.tvLoginTime)
        btnLogout = findViewById(R.id.btnLogout)
        btnProfile = findViewById(R.id.btnProfile)
    }

    private fun displayWelcomeMessage() {
        val username = intent.getStringExtra("USERNAME") ?: "User"
        tvWelcomeMessage.text = "Welcome back, $username!"
    }

    private fun displayLoginTime() {
        val currentTime = SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault()).format(Date())
        tvLoginTime.text = "Logged in on: $currentTime"
    }

    private fun setupClickListeners() {
        btnLogout.setOnClickListener {
            logout()
        }

        btnProfile.setOnClickListener {
            // In a real app, navigate to profile activity
            val username = intent.getStringExtra("USERNAME") ?: "User"
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
    }

    private fun logout() {
        // Clear any session data if needed
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        // Prevent going back to login after successful login
        // You can show a dialog asking if user wants to logout instead
        logout()
    }
}