package com.example.awaimobileapp.ui.profile

class ProfileController(
    private val view: ProfileView,
    private val onOpenChild: () -> Unit,
    private val onOpenGuardian: () -> Unit
) {

    fun start() {
        view.setOnChildClick { onOpenChild() }
        view.setOnGuardianClick { onOpenGuardian() }
    }
}