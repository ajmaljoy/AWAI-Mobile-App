package com.example.awaimobileapp.ui.profile

import com.example.awaimobileapp.model.ChildInfo
import com.example.awaimobileapp.model.ProfileModel

class ChildController(
    private val model: ProfileModel,
    private val view: ChildView,
    private val onClose: () -> Unit
) {

    private var editing = false

    fun start() {
        view.fill(model.getChild())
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

        val dob = view.readDob().trim()
        if (dob.isNotEmpty() && !Regex("\\d{2}-\\d{2}-\\d{4}").matches(dob)) {
            view.showDobError()
            return
        }

        model.saveChild(
            ChildInfo(
                name = view.readName().trim(),
                dateOfBirth = dob,
                address = view.readAddress().trim()
            )
        )
        editing = false
        view.setEditing(false)
        view.showSaved()
    }
}