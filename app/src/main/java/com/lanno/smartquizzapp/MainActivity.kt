package com.lanno.smartquizzapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    private lateinit var etUser: EditText
    private lateinit var etPass: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUser = findViewById(R.id.etUsername)
        etPass = findViewById(R.id.etPassword)

        val btnLogin: Button = findViewById(R.id.btnLogin)
        val btnCreate: Button = findViewById(R.id.btnCreate)

        btnLogin.setOnClickListener {
            // simple demo: accept any non-empty input
            val user = etUser.text.toString().trim()
            if (user.isNotEmpty()) {
                val i = Intent(this, DashboardActivity::class.java)
                i.putExtra("username", user)
                startActivity(i)
            } else {
                etUser.error = "Masukkan username"
            }
        }

        btnCreate.setOnClickListener {
            val i = Intent(this, SignUpActivity::class.java)
            startActivity(i)
        }
    }
}
