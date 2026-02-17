package com.example.authapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LandingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landing)

        val name = intent.getStringExtra("name")
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)

        tvWelcome.text = "Welcome $name 👋"
    }
}