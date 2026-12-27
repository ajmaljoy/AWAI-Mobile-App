package com.example.awaimobileapp.ui.profile

import android.view.View
import android.widget.EditText
import android.widget.Toast
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentChildBinding
import com.example.awaimobileapp.model.ChildInfo

class ChildView(private val binding: FragmentChildBinding) {

    val root: View get() = binding.root

    fun setOnBack(action: () -> Unit) {
        binding.btnBack.setOnClickListener { action() }
    }

    fun setOnAction(action: () -> Unit) {
        binding.tvAction.setOnClickListener { action() }
    }

    fun fill(child: ChildInfo) {
        binding.etChildName.setText(child.name)
        binding.etChildDob.setText(child.dateOfBirth)
        binding.etChildAddress.setText(child.address)
    }

    fun readName(): String = binding.etChildName.text.toString()

    fun readDob(): String = binding.etChildDob.text.toString()

    fun readAddress(): String = binding.etChildAddress.text.toString()

    fun setEditing(editing: Boolean) {
        setEditable(binding.etChildName, editing)
        setEditable(binding.etChildDob, editing)
        setEditable(binding.etChildAddress, editing)
        binding.tvAction.setText(if (editing) R.string.save_child else R.string.edit_child)
        if (editing) {
            binding.etChildName.requestFocus()
        } else {
            binding.root.requestFocus()
        }
    }

    fun showDobError() {
        binding.etChildDob.error = binding.root.context.getString(R.string.error_dob)
        binding.etChildDob.requestFocus()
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