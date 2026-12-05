package com.codequest.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import com.google.android.material.progressindicator.LinearProgressIndicator

class QuizActivity : ScreenActivity() {

    private lateinit var engine: QuizEngine
    private val answers = mutableListOf<Int>()
    private var retryMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val retryIds = intent.getIntArrayExtra("retry_ids")
        retryMode = retryIds != null

        val ids = savedInstanceState?.getIntArray("question_ids")
            ?: retryIds

        val questions = if (ids == null) {
            QuestionRepository.newQuiz()
        } else {
            ids.map { id ->
                QuestionRepository.questions.first { it.id == id }
            }
        }

        engine = QuizEngine(questions)

        // Restore answers and progress after activity recreation.
        val savedAnswers =
            savedInstanceState?.getIntArray("answers")
                ?: intArrayOf()

        val savedIndex =
            savedInstanceState?.getInt("index") ?: 0

        savedAnswers.forEachIndexed { index, answer ->
            engine.submitAnswer(answer)
            answers.add(answer)
            if (index < savedIndex) {
                engine.nextQuestion()
            }
        }

        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putIntArray(
            "question_ids",
            engine.questions.map { it.id }.toIntArray()
        )
        outState.putIntArray("answers", answers.toIntArray())
        outState.putInt("index", engine.currentIndex)
        super.onSaveInstanceState(outState)
    }

    private fun render() {
        content.removeAllViews()

        val question = engine.currentQuestion ?: return
        val selected = engine.selectedAnswer

        label(
            if (retryMode) "Practice mistakes" else "CodeQuest",
            26f, true
        )

        label(
            "Question ${engine.currentIndex + 1} " +
                "of ${engine.questions.size}"
        )

        val progress = LinearProgressIndicator(this)
        progress.max = engine.questions.size
        progress.progress = engine.currentIndex + 1
        content.addView(progress)

        label(question.category, 14f)
        label(question.text, 22f, true)

        question.options.forEachIndexed { index, option ->
            val prefix = if (selected == null) {
                ""
            } else if (index == question.correctIndex) {
                "Correct: "
            } else if (index == selected) {
                "Your answer: "
            } else {
                ""
            }

            val answerButton = button(prefix + option) {
                engine.submitAnswer(index)
                answers.add(index)
                render()
            }
            answerButton.isEnabled = selected == null
        }

        if (selected != null) {
            val correct = selected == question.correctIndex

            val feedback = label(
                if (correct) "Correct! +10 points"
                else "Incorrect. +0 points",
                20f, true
            )

            feedback.accessibilityLiveRegion =
                View.ACCESSIBILITY_LIVE_REGION_POLITE

            label(question.explanation)

            val last =
                engine.currentIndex == engine.questions.lastIndex

            button(
                if (last) "View results" else "Next question"
            ) {
                if (engine.nextQuestion()) {
                    render()
                } else {
                    showResults()
                }
            }
        }

        label("Current score: ${engine.score} points")
    }

    private fun showResults() {

        // Retry sessions do not affect the standard high score.
        if (!retryMode) {
            ScoreRepository(this).record(engine.score)
        }

        val result = Intent(this, ResultActivity::class.java)
        result.putExtra("score", engine.score)
        result.putExtra("percentage", engine.percentage)
        result.putExtra("correct", engine.correctCount)
        result.putExtra("total", engine.questions.size)
        result.putExtra("retry_mode", retryMode)
        result.putExtra(
            "retry_ids",
            engine.wrongQuestions.map { it.id }.toIntArray()
        )

        startActivity(result)
        finish()
    }
}
