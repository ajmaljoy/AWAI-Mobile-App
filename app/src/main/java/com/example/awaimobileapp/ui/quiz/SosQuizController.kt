package com.example.awaimobileapp.ui.quiz

import com.example.awaimobileapp.model.QuizOutcome
import com.example.awaimobileapp.model.SosQuizModel

class SosQuizController(
    private val model: SosQuizModel,
    private val view: SosQuizView,
    private val onClose: () -> Unit,
    private val onDial: (String) -> Unit
) {

    fun start() {
        view.setOnBack { onClose() }
        view.setOnYes { answer(true) }
        view.setOnNo { answer(false) }
        view.setOnRestart {
            model.restart()
            render()
        }
        render()
    }

    private fun answer(yes: Boolean) {
        model.answer(yes)
        render()
    }

    private fun render() {
        if (!model.isFinished) {
            val question = model.currentQuestion ?: return
            view.showQuestion(model.currentIndex + 1, model.questions.size, question.textRes, question.textMiRes)
            return
        }

        val outcome = model.outcome()
        val people = when (outcome) {
            // Critical: 111 is the main action, no one else needed.
            QuizOutcome.EMERGENCY -> emptyList()
            // Serious / okay: iwi social worker + social worker saved in People,
            // falling back to everyone saved if no social worker has been added.
            QuizOutcome.NEEDS_SUPPORT -> model.socialWorkers().ifEmpty { model.everyone() }
            QuizOutcome.OKAY -> model.socialWorkers()
        }

        view.showResult(
            outcome = outcome,
            callPeople = people,
            showEmergency = outcome != QuizOutcome.OKAY,
            emergencyNumber = SosQuizModel.EMERGENCY_NUMBER,
            allPeople = model.everyone(),
            onCall = onDial
        )
    }
}
