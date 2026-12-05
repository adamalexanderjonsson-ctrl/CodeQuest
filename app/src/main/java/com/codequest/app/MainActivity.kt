package com.codequest.app

import android.content.Intent
import android.os.Bundle
import android.widget.TextView

class MainActivity : ScreenActivity() {

    private lateinit var highScore: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        label("CodeQuest", 32f, true)
        label("Learn programming fundamentals.", 20f)

        label(
            "Practice with ten questions covering programming, " +
                "object-oriented programming and algorithms."
        )

        label("Personal best", 18f, true)
        highScore = label("0 points", 28f, true)

        button("Start quiz") {
            startActivity(
                Intent(this, QuizActivity::class.java)
            )
        }

        label(
            "Each correct answer earns 10 points. " +
                "Repeat your mistakes after each quiz."
        )
    }

    override fun onResume() {
        super.onResume()
        highScore.text =
            "${ScoreRepository(this).highScore()} / 100 points"
    }
}
