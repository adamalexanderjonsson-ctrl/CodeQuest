package com.codequest.app

import org.junit.Assert.*
import org.junit.Test
import kotlin.random.Random

class QuizEngineTest {

    private val questions =
        QuestionRepository.questions.take(3)

    @Test
    fun questionBankContainsThirtyQuestions() {
        assertEquals(30, QuestionRepository.questions.size)
    }

    @Test
    fun questionBankContainsValidQuestions() {
        val bank = QuestionRepository.questions
        assertEquals(30, bank.map { it.id }.distinct().size)

        bank.forEach {
            assertEquals(4, it.options.size)
            assertTrue(it.correctIndex in it.options.indices)
            assertTrue(it.explanation.isNotBlank())
        }
    }

    @Test
    fun standardQuizContainsTenUniqueQuestions() {
        val quiz = QuestionRepository.newQuiz(Random(42))
        assertEquals(10, quiz.size)
        assertEquals(10, quiz.map { it.id }.distinct().size)
    }

    @Test
    fun initialScoreIsZero() {
        val engine = QuizEngine(questions)
        assertEquals(0, engine.score)
        assertEquals(0, engine.correctCount)
        assertTrue(engine.wrongQuestions.isEmpty())
    }

    @Test
    fun correctAnswerAwardsTenPoints() {
        val engine = QuizEngine(questions)
        assertTrue(
            engine.submitAnswer(questions[0].correctIndex)
        )
        assertEquals(10, engine.score)
    }

    @Test
    fun incorrectAnswerAwardsZeroPoints() {
        val engine = QuizEngine(questions)
        val wrong = (questions[0].correctIndex + 1) % 4

        assertFalse(engine.submitAnswer(wrong))
        assertEquals(0, engine.score)
    }

    @Test(expected = IllegalStateException::class)
    fun duplicateAnswerIsRejected() {
        val engine = QuizEngine(questions)
        engine.submitAnswer(questions[0].correctIndex)
        engine.submitAnswer(questions[0].correctIndex)
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidAnswerIsRejected() {
        val engine = QuizEngine(questions)
        engine.submitAnswer(5)
    }

    @Test(expected = IllegalStateException::class)
    fun cannotSkipUnansweredQuestion() {
        val engine = QuizEngine(questions)
        engine.nextQuestion()
    }

    @Test
    fun incorrectQuestionsCanBeRepeated() {
        val engine = QuizEngine(questions)

        engine.submitAnswer(
            (questions[0].correctIndex + 1) % 4
        )
        engine.nextQuestion()

        engine.submitAnswer(questions[1].correctIndex)
        engine.nextQuestion()

        engine.submitAnswer(
            (questions[2].correctIndex + 1) % 4
        )
        engine.nextQuestion()

        val retry = QuizEngine(engine.wrongQuestions)

        assertEquals(
            listOf(questions[0], questions[2]),
            retry.questions
        )
        assertEquals(0, retry.score)
    }

    @Test
    fun finalPercentageIsCalculatedCorrectly() {
        val engine = QuizEngine(questions)

        engine.submitAnswer(questions[0].correctIndex)
        engine.nextQuestion()

        engine.submitAnswer(questions[1].correctIndex)
        engine.nextQuestion()

        engine.submitAnswer(
            (questions[2].correctIndex + 1) % 4
        )
        engine.nextQuestion()

        assertEquals(20, engine.score)
        assertEquals(66, engine.percentage)
        assertTrue(engine.isFinished)
    }

    @Test
    fun perfectQuizProducesMaximumScore() {
        val quiz = QuestionRepository.newQuiz(Random(42))
        val engine = QuizEngine(quiz)

        quiz.forEach {
            engine.submitAnswer(it.correctIndex)
            engine.nextQuestion()
        }

        assertEquals(100, engine.score)
        assertEquals(100, engine.percentage)
        assertTrue(engine.isFinished)
        assertTrue(engine.wrongQuestions.isEmpty())
    }
}
