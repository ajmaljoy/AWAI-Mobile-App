package com.example.awaimobileapp.ui.home

import com.example.awaimobileapp.model.SosModel

class HomeController(
    private val model: SosModel,
    private val view: HomeView,
    private val onOpenQuiz: () -> Unit
) {

    fun start() {
        // Tapping SOS opens the question flow, which decides who to call.
        view.setOnSosClick { onOpenQuiz() }
        model.setListener { status -> view.render(status) }
    }

    fun stop() {
        model.release()
    }
}