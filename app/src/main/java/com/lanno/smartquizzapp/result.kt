package com.lanno.smartquizzapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import android.content.Intent

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 1)

        val tvScore: TextView = findViewById(R.id.tvScore)
        val tvDetail: TextView = findViewById(R.id.tvDetail)
        val btnRetake: Button = findViewById(R.id.btnRetake)
        val btnBack: Button = findViewById(R.id.btnBack)

        val percent = (score * 100) / total
        tvScore.text = "$percent%"

        tvDetail.text = "Kamu menjawab $score dari $total soal. Pelajari materi lebih lanjut untuk meningkatkan skor."

        btnRetake.setOnClickListener {
            // kembali ke dashboard
            val i = Intent(this, DashboardActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(i)
            finish()
        }
        btnBack.setOnClickListener {
            finish()
        }
    }
}
