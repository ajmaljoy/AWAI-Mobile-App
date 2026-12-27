package com.example.awaimobileapp.ui.people

import com.example.awaimobileapp.model.PeopleModel
import com.example.awaimobileapp.model.Person

class PersonFormController(
    private val model: PeopleModel,
    private val view: PersonFormView,
    personId: Long?,
    private val onClose: () -> Unit
) {

    private val existing: Person? = personId?.let { model.getById(it) }

    fun start() {
        view.setEditMode(existing != null)
        existing?.let { view.fill(it) }
        view.setOnBack(onClose)
        view.setOnSave { save() }
        view.setOnRemove {
            existing?.let { person ->
                view.confirmRemove(person.name) {
                    model.remove(person.id)
                    onClose()
                }
            }
        }
    }

    private fun save() {
        val name = view.readName().trim()
        val phone = view.readPhone().trim()
        val relationship = view.readRelationship()

        if (name.isEmpty()) {
            view.showNameError()
            return
        }
        if (relationship == null) {
            view.showRelationshipError()
            return
        }
        if (phone.length < 3) {
            view.showPhoneError()
            return
        }

        if (existing != null) {
            model.update(
                existing.copy(
                    name = name,
                    relationship = relationship,
                    phone = phone,
                    appointedByOt = view.readAppointed()
                )
            )
        } else {
            model.add(name, relationship, phone, view.readAppointed())
        }
        onClose()
    }
}