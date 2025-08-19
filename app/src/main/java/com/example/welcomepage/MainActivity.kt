package com.example.welcomepage

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvForgotPassword: TextView
    private lateinit var tvLastUser: TextView

    private lateinit var sharedPreferences: SharedPreferences
    private var loginAttempts = 0
    private val maxAttempts = 3

    // Demo credentials
    private val validUsername = "admin"
    private val validPassword = "password123"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupSharedPreferences()
        displayLastUser()
        setupClickListeners()
    }

    private fun initViews() {
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)
        tvLastUser = findViewById(R.id.tvLastUser)
    }

    private fun setupSharedPreferences() {
        sharedPreferences = getSharedPreferences("LoginPrefs", MODE_PRIVATE)
        loginAttempts = sharedPreferences.getInt("login_attempts", 0)
    }

    private fun displayLastUser() {
        val lastUser = sharedPreferences.getString("last_user", "")
        if (lastUser?.isNotEmpty() == true) {
            tvLastUser.text = "Last logged in: $lastUser"
            etUsername.setText(lastUser)
        }
    }

    private fun setupClickListeners() {
        btnLogin.setOnClickListener {
            performLogin()
        }

        tvForgotPassword.setOnClickListener {
            showForgotPasswordDialog()
        }
    }

    private fun performLogin() {
        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // Input validation
        if (!validateInput(username, password)) {
            return
        }

        // Check login attempts
        if (loginAttempts >= maxAttempts) {
            Toast.makeText(this, "Too many failed attempts. Please try again later.", Toast.LENGTH_LONG).show()
            return
        }

        // Authenticate user
        if (authenticateUser(username, password)) {
            // Successful login
            loginAttempts = 0
            saveUserPreferences(username)
            navigateToWelcome(username)
        } else {
            // Failed login
            loginAttempts++
            saveLoginAttempts()

            val remainingAttempts = maxAttempts - loginAttempts
            if (remainingAttempts > 0) {
                Toast.makeText(this, "Invalid credentials. $remainingAttempts attempts remaining.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Maximum login attempts reached.", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun validateInput(username: String, password: String): Boolean {
        return when {
            username.isEmpty() -> {
                etUsername.error = "Username is required"
                etUsername.requestFocus()
                false
            }
            password.isEmpty() -> {
                etPassword.error = "Password is required"
                etPassword.requestFocus()
                false
            }
            password.length < 6 -> {
                etPassword.error = "Password must be at least 6 characters"
                etPassword.requestFocus()
                false
            }
            else -> true
        }
    }

    private fun authenticateUser(username: String, password: String): Boolean {
        return username == validUsername && password == validPassword
    }

    private fun saveUserPreferences(username: String) {
        val editor = sharedPreferences.edit()
        editor.putString("last_user", username)
        editor.putInt("login_attempts", 0)
        editor.apply()
    }

    private fun saveLoginAttempts() {
        val editor = sharedPreferences.edit()
        editor.putInt("login_attempts", loginAttempts)
        editor.apply()
    }

    private fun navigateToWelcome(username: String) {
        val intent = Intent(this, WelcomeActivity::class.java)
        intent.putExtra("USERNAME", username)
        startActivity(intent)
        finish() // Optional: prevent going back to login
    }

    private fun showForgotPasswordDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Forgot Password")
        builder.setMessage("For demo purposes:\nUsername: admin\nPassword: password123\n\nIn a real app, you would implement password recovery via email or SMS.")
        builder.setPositiveButton("OK") { dialog, _ ->
            dialog.dismiss()
        }
        builder.setNegativeButton("Reset Attempts") { dialog, _ ->
            resetLoginAttempts()
            dialog.dismiss()
        }
        builder.show()
    }

    private fun resetLoginAttempts() {
        loginAttempts = 0
        saveLoginAttempts()
        Toast.makeText(this, "Login attempts reset.", Toast.LENGTH_SHORT).show()
    }
}