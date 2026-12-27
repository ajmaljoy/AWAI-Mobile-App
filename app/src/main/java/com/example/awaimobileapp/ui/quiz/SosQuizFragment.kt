package com.example.awaimobileapp.ui.quiz

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentSosQuizBinding
import com.example.awaimobileapp.model.PeopleModel
import com.example.awaimobileapp.model.SosQuizModel

class SosQuizFragment : Fragment() {

    private var controller: SosQuizController? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentSosQuizBinding.inflate(inflater, container, false)
        val view = SosQuizView(binding)
        controller = SosQuizController(
            model = SosQuizModel(PeopleModel.get(requireContext())),
            view = view,
            onClose = { parentFragmentManager.popBackStack() },
            onDial = { phone -> dial(phone) }
        )
        return view.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        controller?.start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        controller = null
    }

    private fun dial(phone: String) {
        try {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + Uri.encode(phone))))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(requireContext(), R.string.error_no_dialer, Toast.LENGTH_SHORT).show()
        }
    }
}
