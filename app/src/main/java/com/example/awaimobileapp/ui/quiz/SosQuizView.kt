package com.example.awaimobileapp.ui.quiz

import android.content.Context
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentSosQuizBinding
import com.example.awaimobileapp.model.Person
import com.example.awaimobileapp.model.QuizOutcome
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class SosQuizView(private val binding: FragmentSosQuizBinding) {

    private val context: Context = binding.root.context

    val root: View get() = binding.root

    fun setOnBack(action: () -> Unit) {
        binding.btnBack.setOnClickListener { action() }
    }

    fun setOnYes(action: () -> Unit) {
        binding.btnYes.setOnClickListener { action() }
    }

    fun setOnNo(action: () -> Unit) {
        binding.btnNo.setOnClickListener { action() }
    }

    fun setOnRestart(action: () -> Unit) {
        binding.btnRestart.setOnClickListener { action() }
    }

    fun showQuestion(number: Int, total: Int, questionRes: Int, questionMiRes: Int) {
        binding.quizGroup.visibility = View.VISIBLE
        binding.resultGroup.visibility = View.GONE
        binding.tvProgress.text = context.getString(R.string.quiz_progress, number, total)
        binding.tvQuestion.setText(questionRes)
        binding.tvQuestionMi.setText(questionMiRes)
    }

    /**
     * @param callPeople who to call from the People screen (may be empty)
     * @param showEmergency whether to show the "Call 111" button
     */
    fun showResult(
        outcome: QuizOutcome,
        callPeople: List<Person>,
        showEmergency: Boolean,
        emergencyNumber: String,
        allPeople: List<Person>,
        onCall: (String) -> Unit
    ) {
        binding.quizGroup.visibility = View.GONE
        binding.resultGroup.visibility = View.VISIBLE

        when (outcome) {
            QuizOutcome.EMERGENCY -> {
                setResultText(
                    R.string.quiz_result_emergency, R.string.quiz_result_emergency_mi,
                    R.string.quiz_result_emergency_msg, R.string.quiz_result_emergency_msg_mi
                )
            }
            QuizOutcome.NEEDS_SUPPORT -> {
                setResultText(
                    R.string.quiz_result_support, R.string.quiz_result_support_mi,
                    R.string.quiz_result_support_msg, R.string.quiz_result_support_msg_mi
                )
            }
            QuizOutcome.OKAY -> {
                setResultText(
                    R.string.quiz_result_okay, R.string.quiz_result_okay_mi,
                    R.string.quiz_result_okay_msg, R.string.quiz_result_okay_msg_mi
                )
            }
        }

        val container = binding.contactsContainer
        container.removeAllViews()

        if (showEmergency) {
            container.addView(
                callButton(
                    context.getString(R.string.quiz_call_emergency, emergencyNumber),
                    R.drawable.bg_sos_pill
                ) { onCall(emergencyNumber) }
            )
        }

        callPeople.forEach { person ->
            container.addView(
                callButton(personLabel(person), R.drawable.bg_btn_primary) { onCall(person.phone) }
            )
        }

        if (callPeople.isEmpty() && outcome != QuizOutcome.EMERGENCY) {
            container.addView(
                TextView(context).apply {
                    setText(R.string.quiz_no_contacts)
                    setTextColor(context.getColor(R.color.white))
                    textSize = 20f
                }
            )
        }

        // "Other": let the person pick anyone saved on the People screen
        container.addView(
            callButton(context.getString(R.string.quiz_call_other), R.drawable.bg_btn_light) {
                showPersonPicker(allPeople, onCall)
            }
        )

    }

    private fun setResultText(titleRes: Int, titleMiRes: Int, messageRes: Int, messageMiRes: Int) {
        binding.tvResultTitle.setText(titleRes)
        binding.tvResultTitleMi.setText(titleMiRes)
        binding.tvResultMessage.setText(messageRes)
        binding.tvResultMessageMi.setText(messageMiRes)
    }

    private fun personLabel(person: Person): String = context.getString(
        R.string.quiz_call_person,
        person.name,
        context.getString(person.relationship.englishRes),
        context.getString(person.relationship.maoriRes)
    )

    private fun showPersonPicker(people: List<Person>, onCall: (String) -> Unit) {
        if (people.isEmpty()) {
            Toast.makeText(context, R.string.quiz_no_contacts, Toast.LENGTH_LONG).show()
            return
        }

        val labels = people.map { personLabel(it) }.toTypedArray()
        var selected = -1

        val dialog = MaterialAlertDialogBuilder(context)
            .setTitle(R.string.quiz_choose_person)
            .setSingleChoiceItems(labels, -1) { d, which ->
                selected = which
                (d as AlertDialog).getButton(AlertDialog.BUTTON_POSITIVE).isEnabled = true
            }
            .setPositiveButton("Call", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {
            val callButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            val cancelButton = dialog.getButton(AlertDialog.BUTTON_NEGATIVE)

            callButton.isEnabled = false

            callButton.setOnClickListener {
                if (selected >= 0) {
                    onCall(people[selected].phone)
                    dialog.dismiss()
                }
            }

            cancelButton.setOnClickListener {
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    private fun callButton(label: String, backgroundRes: Int, onClick: () -> Unit): TextView {
        return TextView(context).apply {
            text = label
            setBackgroundResource(backgroundRes)
            setTextColor(context.getColor(R.color.people_text_dark))
            textSize = 22f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            gravity = Gravity.CENTER
            isClickable = true
            isFocusable = true
            setPadding(dp(20), dp(12), dp(20), dp(12))
            minHeight = dp(68)
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = dp(12) }
            setOnClickListener { onClick() }
        }
    }

    private fun dp(value: Int): Int = (value * context.resources.displayMetrics.density).toInt()
}
