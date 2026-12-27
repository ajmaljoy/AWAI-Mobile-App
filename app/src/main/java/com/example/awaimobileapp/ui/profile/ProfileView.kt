package com.example.awaimobileapp.ui.profile

import android.view.View
import com.example.awaimobileapp.databinding.FragmentProfileBinding

class ProfileView(private val binding: FragmentProfileBinding) {

    val root: View get() = binding.root

    fun setOnChildClick(action: () -> Unit) {
        binding.rowChild.setOnClickListener { action() }
    }

    fun setOnGuardianClick(action: () -> Unit) {
        binding.rowGuardian.setOnClickListener { action() }
    }
}