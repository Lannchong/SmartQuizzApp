package com.lanno.smartquizzapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText

class SignUpActivity : AppCompatActivity() {
    private lateinit var etUser: EditText
    private lateinit var etPass: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        etUser = findViewById(R.id.etSignUsername)
        etPass = findViewById(R.id.etSignPassword)
        val btnSign: Button = findViewById(R.id.btnSign)
        val btnLoginFromSign: Button = findViewById(R.id.btnLoginFromSign)

        btnSign.setOnClickListener {
            val u = etUser.text.toString().trim()
            if (u.isNotEmpty()) {
                // For demo purpose: go to dashboard
                val i = Intent(this, DashboardActivity::class.java)
                i.putExtra("username", u)
                startActivity(i)
                finish()
            } else {
                etUser.error = "Isi username"
            }
        }

        btnLoginFromSign.setOnClickListener {
            finish() // kembali ke Login
        }
    }
}
