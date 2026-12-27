package com.example.awaimobileapp.ui.people

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.awaimobileapp.databinding.FragmentPeopleBinding
import com.example.awaimobileapp.model.Person

class PeopleView(private val binding: FragmentPeopleBinding) {

    private val adapter = PersonAdapter()

    val root: View get() = binding.root

    init {
        binding.recyclerPeople.layoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerPeople.adapter = adapter
    }

    fun setOnAddClick(action: () -> Unit) {
        binding.btnAdd.setOnClickListener { action() }
    }

    fun setOnCallClick(action: (Person) -> Unit) {
        adapter.onCall = action
    }

    fun setOnEditClick(action: (Person) -> Unit) {
        adapter.onEdit = action
    }

    fun render(people: List<Person>) {
        adapter.submitList(people)
        binding.emptyState.visibility = if (people.isEmpty()) View.VISIBLE else View.GONE
    }
}