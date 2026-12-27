package com.example.awaimobileapp.ui.profile

import com.example.awaimobileapp.model.GuardianInfo
import com.example.awaimobileapp.model.ProfileModel

class GuardianController(
    private val model: ProfileModel,
    private val view: GuardianView,
    private val onClose: () -> Unit
) {

    private var editing = false

    fun start() {
        view.fill(model.getGuardians())
        view.setEditing(false)
        view.setOnBack(onClose)
        view.setOnAction { onAction() }
    }

    private fun onAction() {
        if (!editing) {
            editing = true
            view.setEditing(true)
            return
        }

        model.saveGuardians(
            GuardianInfo(
                mother = view.readMother().trim(),
                father = view.readFather().trim()
            )
        )
        editing = false
        view.setEditing(false)
        view.showSaved()
    }
}