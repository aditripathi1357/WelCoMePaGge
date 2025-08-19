package com.example.welcomepage

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvUsername: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvJoinDate: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        initViews()
        displayProfileInfo()
        setupClickListeners()
    }

    private fun initViews() {
        tvUsername = findViewById(R.id.tvUsername)
        tvEmail = findViewById(R.id.tvEmail)
        tvJoinDate = findViewById(R.id.tvJoinDate)
        btnBack = findViewById(R.id.btnBack)
    }

    private fun displayProfileInfo() {
        val username = intent.getStringExtra("USERNAME") ?: "User"
        tvUsername.text = "Username: $username"
        tvEmail.text = "Email: ${username.lowercase()}@example.com"
        tvJoinDate.text = "Member since: January 2024"
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }
    }
}