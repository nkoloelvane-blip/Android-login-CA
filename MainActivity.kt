package com.example.authapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val spinner = findViewById<Spinner>(R.id.spGender)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        val btnSignup = findViewById<Button>(R.id.btnSignup)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        prefs = getSharedPreferences("UsersDB", MODE_PRIVATE)

        val genders = arrayOf("Select Gender", "Male", "Female")
        spinner.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, genders)

        btnSignup.setOnClickListener {
            val name = etName.text.toString()
            val email = etEmail.text.toString()
            val phone = etPhone.text.toString()
            val gender = spinner.selectedItem.toString()
            val password = etPassword.text.toString()

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tvMessage.text = "Invalid email format"
                return@setOnClickListener
            }

            if (password.length < 8) {
                tvMessage.text = "Password must be at least 8 characters"
                return@setOnClickListener
            }

            if (phone.length > 9) {
                tvMessage.text = "Phone must be max 9 digits"
                return@setOnClickListener
            }

            if (prefs.contains(email)) {
                tvMessage.text = "User already exists"
                return@setOnClickListener
            }

            val editor = prefs.edit()
            editor.putString(email, "$name|$phone|$gender|$password")
            editor.apply()

            tvMessage.text = "Registration successful"
        }

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            val data = prefs.getString(email, null)

            if (data == null) {
                tvMessage.text = "User not found"
                return@setOnClickListener
            }

            val parts = data.split("|")
            if (parts[3] != password) {
                tvMessage.text = "Invalid login credentials"
                return@setOnClickListener
            }

            val intent = Intent(this, LandingActivity::class.java)
            intent.putExtra("name", parts[0])
            startActivity(intent)
        }
    }
}