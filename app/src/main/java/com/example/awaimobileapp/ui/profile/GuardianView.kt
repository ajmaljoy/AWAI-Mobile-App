package com.example.awaimobileapp.ui.profile

import android.view.View
import android.widget.EditText
import android.widget.Toast
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentGuardianBinding
import com.example.awaimobileapp.model.GuardianInfo

class GuardianView(private val binding: FragmentGuardianBinding) {

    val root: View get() = binding.root

    fun setOnBack(action: () -> Unit) {
        binding.btnBack.setOnClickListener { action() }
    }

    fun setOnAction(action: () -> Unit) {
        binding.tvAction.setOnClickListener { action() }
    }

    fun fill(guardians: GuardianInfo) {
        binding.etMother.setText(guardians.mother)
        binding.etFather.setText(guardians.father)
    }

    fun readMother(): String = binding.etMother.text.toString()

    fun readFather(): String = binding.etFather.text.toString()

    fun setEditing(editing: Boolean) {
        setEditable(binding.etMother, editing)
        setEditable(binding.etFather, editing)
        binding.tvAction.setText(if (editing) R.string.save_guardian else R.string.edit_guardian)
        if (editing) {
            binding.etMother.requestFocus()
        } else {
            binding.root.requestFocus()
        }
    }

    fun showSaved() {
        Toast.makeText(binding.root.context, R.string.saved, Toast.LENGTH_SHORT).show()
    }

    private fun setEditable(field: EditText, editable: Boolean) {
        field.isFocusable = editable
        field.isFocusableInTouchMode = editable
        field.isCursorVisible = editable
        field.isLongClickable = editable
        field.isClickable = editable
    }
}