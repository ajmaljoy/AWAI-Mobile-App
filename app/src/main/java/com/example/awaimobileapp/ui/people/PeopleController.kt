package com.example.awaimobileapp.ui.people

import com.example.awaimobileapp.model.PeopleModel
import com.example.awaimobileapp.model.Person

class PeopleController(
    private val model: PeopleModel,
    private val view: PeopleView,
    private val onOpenForm: (Long?) -> Unit,
    private val onDial: (String) -> Unit
) {

    private val listener: (List<Person>) -> Unit = { people -> view.render(people) }

    fun start() {
        view.setOnAddClick { onOpenForm(null) }
        view.setOnEditClick { person -> onOpenForm(person.id) }
        view.setOnCallClick { person -> onDial(person.phone) }
        model.addListener(listener)
        view.render(model.getAll())
    }

    fun stop() {
        model.removeListener(listener)
    }
}