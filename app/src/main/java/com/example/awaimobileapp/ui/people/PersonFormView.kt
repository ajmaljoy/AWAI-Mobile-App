package com.example.awaimobileapp.ui.people

import android.content.Context
import android.view.View
import android.widget.Toast
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentPersonFormBinding
import com.example.awaimobileapp.model.Person
import com.example.awaimobileapp.model.Relationship
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class PersonFormView(private val binding: FragmentPersonFormBinding) {

    private val context: Context = binding.root.context
    private val adapter = RelationshipAdapter(context)
    private var appointed = false

    val root: View get() = binding.root

    init {
        binding.spRelationship.adapter = adapter
        binding.tvYes.setOnClickListener { setAppointed(true) }
        binding.tvNo.setOnClickListener { setAppointed(false) }
        setAppointed(false)
    }

    fun setEditMode(editing: Boolean) {
        binding.tvFormTitle.setText(if (editing) R.string.edit_person else R.string.add_person)
        binding.tvFormSubtitle.setText(if (editing) R.string.edit_person_mi else R.string.add_person_mi)
        binding.tvSave.setText(if (editing) R.string.edit_person else R.string.add_person)
        binding.tvRemove.visibility = if (editing) View.VISIBLE else View.GONE
    }

    fun fill(person: Person) {
        binding.etName.setText(person.name)
        binding.spRelationship.setSelection(adapter.positionOf(person.relationship))
        binding.etPhone.setText(person.phone)
        setAppointed(person.appointedByOt)
    }

    fun setOnBack(action: () -> Unit) {
        binding.btnBack.setOnClickListener { action() }
    }

    fun setOnSave(action: () -> Unit) {
        binding.tvSave.setOnClickListener { action() }
    }

    fun setOnRemove(action: () -> Unit) {
        binding.tvRemove.setOnClickListener { action() }
    }

    fun readName(): String = binding.etName.text.toString()

    fun readPhone(): String = binding.etPhone.text.toString()

    fun readRelationship(): Relationship? = adapter.getItem(binding.spRelationship.selectedItemPosition)

    fun readAppointed(): Boolean = appointed

    fun showNameError() {
        binding.etName.error = context.getString(R.string.error_name)
        binding.etName.requestFocus()
    }

    fun showRelationshipError() {
        Toast.makeText(context, R.string.error_relationship, Toast.LENGTH_SHORT).show()
    }

    fun showPhoneError() {
        binding.etPhone.error = context.getString(R.string.error_phone)
        binding.etPhone.requestFocus()
    }

    fun confirmRemove(name: String, onConfirm: () -> Unit) {
        MaterialAlertDialogBuilder(context)
            .setTitle(R.string.remove_title)
            .setMessage(context.getString(R.string.remove_message, name))
            .setPositiveButton(R.string.remove_confirm) { _, _ -> onConfirm() }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun setAppointed(value: Boolean) {
        appointed = value
        binding.tvYes.isSelected = value
        binding.tvNo.isSelected = !value
    }
}