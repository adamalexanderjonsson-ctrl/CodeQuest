package com.codequest.app

import android.content.Intent
import android.os.Bundle

class ResultActivity : ScreenActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val score = intent.getIntExtra("score", 0)
        val percentage = intent.getIntExtra("percentage", 0)
        val correct = intent.getIntExtra("correct", 0)
        val total = intent.getIntExtra("total", 10)
        val retryMode = intent.getBooleanExtra("retry_mode", false)

        val wrongIds =
            intent.getIntArrayExtra("retry_ids") ?: intArrayOf()

        label(
            if (retryMode) "Practice results" else "Quiz results",
            28f, true
        )

        label("$percentage%", 44f, true)
        label("$score / ${total * 10} points", 22f)
        label("$correct correct answers")
        label("${total - correct} incorrect answers")

        label(
            "Personal best: " +
                "${ScoreRepository(this).highScore()} / 100",
            18f, true
        )

        if (wrongIds.isNotEmpty()) {
            button("Retry mistakes") {
                val retry = Intent(this, QuizActivity::class.java)
                retry.putExtra("retry_ids", wrongIds)
                startActivity(retry)
                finish()
            }
        } else {
            label("Excellent! All answers are correct.")
        }

        button("New quiz") {
            startActivity(
                Intent(this, QuizActivity::class.java)
            )
            finish()
        }

        button("Home") {
            val home = Intent(this, MainActivity::class.java)
            home.addFlags(
                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
            )
            startActivity(home)
            finish()
        }
    }
}
