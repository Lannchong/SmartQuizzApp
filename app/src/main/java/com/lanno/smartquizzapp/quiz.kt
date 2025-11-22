package com.lanno.smartquizzapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class QuizActivity : AppCompatActivity() {

    data class Question(val q: String, val options: List<String>, val correctIndex: Int)

    private val questions = listOf(
        Question("Planet terbesar di tata surya adalah...", listOf("Bumi","Mars","Jupiter","Saturnus"), 2),
        Question("Siapa proklamator Indonesia?", listOf("Soekarno & Hatta","Sudirman","Sukarno","Hatta"), 0),
        Question("Ibukota Indonesia adalah?", listOf("Bandung","Jakarta","Surabaya","Yogyakarta"), 1)
    )

    private var index = 0
    private var score = 0

    private lateinit var tvQIndex: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var rgOptions: RadioGroup
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        tvQIndex = findViewById(R.id.tvQuestionIndex)
        tvQuestion = findViewById(R.id.tvQuestion)
        rgOptions = findViewById(R.id.rgOptions)
        btnNext = findViewById(R.id.btnNext)

        showQuestion()

        btnNext.setOnClickListener {
            val checkedId = rgOptions.checkedRadioButtonId
            if (checkedId == -1) {
                Toast.makeText(this, "Pilih jawaban dulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val rb = findViewById<RadioButton>(checkedId)
            val answerIndex = when (checkedId) {
                R.id.rbA -> 0
                R.id.rbB -> 1
                R.id.rbC -> 2
                R.id.rbD -> 3
                else -> -1
            }
            if (answerIndex == questions[index].correctIndex) score++

            index++
            if (index >= questions.size) {
                // selesai
                val i = Intent(this, ResultActivity::class.java)
                i.putExtra("score", score)
                i.putExtra("total", questions.size)
                startActivity(i)
                finish()
            } else {
                showQuestion()
            }
        }
    }

    private fun showQuestion() {
        val q = questions[index]
        tvQIndex.text = "${index+1}/${questions.size}"
        tvQuestion.text = q.q
        // set radio button texts
        val rbA = findViewById<RadioButton>(R.id.rbA)
        val rbB = findViewById<RadioButton>(R.id.rbB)
        val rbC = findViewById<RadioButton>(R.id.rbC)
        val rbD = findViewById<RadioButton>(R.id.rbD)
        rbA.text = "A. ${q.options[0]}"
        rbB.text = "B. ${q.options[1]}"
        rbC.text = "C. ${q.options[2]}"
        rbD.text = "D. ${q.options[3]}"
        rgOptions.clearCheck()
    }
}
