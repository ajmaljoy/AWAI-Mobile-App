package com.example.awaimobileapp.model

import androidx.annotation.StringRes
import com.example.awaimobileapp.R

enum class QuizSeverity { SAFE_CHECK, CRITICAL, SERIOUS, CHECK_IN }

enum class QuizOutcome { EMERGENCY, NEEDS_SUPPORT, OKAY }

data class QuizQuestion(
    @StringRes val textRes: Int,
    @StringRes val textMiRes: Int,
    val severity: QuizSeverity
)

/**
 * Holds the 10 questions and the answers given after the SOS button is tapped.
 *
 * - The first question is "Are you safe now?": Yes -> OKAY end screen straight away,
 *   No -> the remaining questions follow.
 * - Any YES to a CRITICAL question            -> EMERGENCY (call 111)
 * - Any YES to a SERIOUS question, or a NO
 *   to a CHECK_IN question                    -> NEEDS_SUPPORT (call iwi social worker / social worker)
 * - Otherwise                                 -> OKAY
 */
class SosQuizModel(private val peopleModel: PeopleModel) {

    val questions: List<QuizQuestion> = listOf(
        // First question: "Are you safe now?"  Yes -> straight to the end screen.
        QuizQuestion(R.string.quiz_q_safe, R.string.quiz_q_safe_mi, QuizSeverity.SAFE_CHECK),
        QuizQuestion(R.string.quiz_q1, R.string.quiz_q1_mi, QuizSeverity.CRITICAL),
        QuizQuestion(R.string.quiz_q2, R.string.quiz_q2_mi, QuizSeverity.CRITICAL),
        QuizQuestion(R.string.quiz_q3, R.string.quiz_q3_mi, QuizSeverity.CRITICAL),
        QuizQuestion(R.string.quiz_q4, R.string.quiz_q4_mi, QuizSeverity.CRITICAL),
        QuizQuestion(R.string.quiz_q5, R.string.quiz_q5_mi, QuizSeverity.SERIOUS),
        QuizQuestion(R.string.quiz_q6, R.string.quiz_q6_mi, QuizSeverity.SERIOUS),
        QuizQuestion(R.string.quiz_q7, R.string.quiz_q7_mi, QuizSeverity.SERIOUS),
        QuizQuestion(R.string.quiz_q8, R.string.quiz_q8_mi, QuizSeverity.SERIOUS),
        QuizQuestion(R.string.quiz_q10, R.string.quiz_q10_mi, QuizSeverity.CHECK_IN)
    )

    private val answers = mutableListOf<Boolean>() // true = Yes
    private var safeNow = false // answered Yes to the first question

    val currentIndex: Int get() = answers.size
    val isFinished: Boolean get() = safeNow || answers.size >= questions.size
    val currentQuestion: QuizQuestion? get() = questions.getOrNull(answers.size)

    fun answer(yes: Boolean) {
        if (isFinished) return
        answers.add(yes)
        // "Are you safe now?" answered Yes -> skip the rest and go to the end screen
        if (answers.size == 1 && yes) safeNow = true
    }

    fun answerAt(index: Int): Boolean? = answers.getOrNull(index)

    fun restart() {
        answers.clear()
        safeNow = false
    }

    fun outcome(): QuizOutcome {
        var critical = false
        var serious = false
        questions.forEachIndexed { i, q ->
            val yes = answers.getOrNull(i) ?: return@forEachIndexed
            when (q.severity) {
                QuizSeverity.SAFE_CHECK -> if (!yes) serious = true
                QuizSeverity.CRITICAL -> if (yes) critical = true
                QuizSeverity.SERIOUS -> if (yes) serious = true
                QuizSeverity.CHECK_IN -> if (!yes) serious = true
            }
        }
        return when {
            critical -> QuizOutcome.EMERGENCY
            serious -> QuizOutcome.NEEDS_SUPPORT
            else -> QuizOutcome.OKAY
        }
    }

    /** Iwi social worker(s) and social worker(s) saved on the People screen. */
    fun socialWorkers(): List<Person> {
        val all = peopleModel.getAll()
        val iwi = all.filter { it.relationship == Relationship.IWI_SOCIAL_WORKER }
        val social = all.filter { it.relationship == Relationship.SOCIAL_WORKER }
        return iwi + social
    }

    /** Everyone saved on the People screen (fallback when no social worker has been added). */
    fun everyone(): List<Person> = peopleModel.getAll()

    companion object {
        const val EMERGENCY_NUMBER = "111"
    }
}
