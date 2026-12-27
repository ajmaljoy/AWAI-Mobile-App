package com.example.awaimobileapp.ui.home

import android.view.View
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentHomeBinding
import com.example.awaimobileapp.model.SosStatus

class HomeView(private val binding: FragmentHomeBinding) {

    val root: View get() = binding.root

    fun setOnSosClick(action: () -> Unit) {
        binding.sosButton.setOnClickListener { action() }
    }

    fun render(status: SosStatus) {
        when (status) {
            SosStatus.IDLE -> show(R.string.get_help, R.string.get_help_mi, true)
            SosStatus.SENDING -> show(R.string.sending, R.string.sending_mi, false)
            SosStatus.SENT -> show(R.string.help_sent, R.string.help_sent_mi, false)
            SosStatus.FAILED -> show(R.string.try_again, R.string.try_again_mi, true)
        }
    }

    private fun show(englishRes: Int, maoriRes: Int, enabled: Boolean) {
        binding.tvGetHelp.setText(englishRes)
        binding.tvGetHelpMi.setText(maoriRes)
        binding.sosButton.isEnabled = enabled
        binding.sosButton.alpha = if (enabled) 1f else 0.75f
    }
}