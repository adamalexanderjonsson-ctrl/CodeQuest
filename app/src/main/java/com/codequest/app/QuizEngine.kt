package com.codequest.app

/**
 * Manages quiz progress independently of the Android interface.
 */
class QuizEngine(val questions: List<Question>) {

    init {
        require(questions.isNotEmpty())
    }

    private val answers = mutableMapOf<Int, Int>()

    var currentIndex = 0
        private set

    val currentQuestion: Question?
        get() = questions.getOrNull(currentIndex)

    val isFinished: Boolean
        get() = currentIndex >= questions.size

    val correctCount: Int
        get() = questions.count {
            answers[it.id] == it.correctIndex
        }

    val score: Int
        get() = correctCount * 10

    val percentage: Int
        get() = correctCount * 100 / questions.size

    val wrongQuestions: List<Question>
        get() = questions.filter {
            answers.containsKey(it.id) &&
                answers[it.id] != it.correctIndex
        }

    val selectedAnswer: Int?
        get() = currentQuestion?.let { answers[it.id] }

    fun submitAnswer(index: Int): Boolean {
        val question = checkNotNull(currentQuestion)
        require(index in question.options.indices)
        check(!answers.containsKey(question.id))

        answers[question.id] = index
        return index == question.correctIndex
    }

    fun nextQuestion(): Boolean {
        check(!isFinished)
        check(selectedAnswer != null)
        currentIndex++
        return !isFinished
    }
}
