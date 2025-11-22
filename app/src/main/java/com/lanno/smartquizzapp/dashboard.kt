package com.lanno.smartquizzapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView

class DashboardActivity : AppCompatActivity() {

    private lateinit var rvQuizzes: RecyclerView
    private lateinit var tvUserName: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvUserName = findViewById(R.id.tvUserName)
        rvQuizzes = findViewById(R.id.rvQuizzes)
        val username = intent.getStringExtra("username") ?: "User name"
        tvUserName.text = username

        rvQuizzes.layoutManager = LinearLayoutManager(this)
        val quizzes = listOf(
            Quiz("Cerdas Cermat Online", "Topik: Pengetahuan umum"),
            Quiz("Pancasila Challenge", "Topik: Pancasila"),
            Quiz("Fakta Sains", "Topik: Sains")
        )
        val adapter = QuizAdapter(quizzes) { quiz ->
            // start quiz activity with selected quiz
            val i = Intent(this, QuizActivity::class.java)
            i.putExtra("quizTitle", quiz.title)
            startActivity(i)
        }
        rvQuizzes.adapter = adapter
    }
}
