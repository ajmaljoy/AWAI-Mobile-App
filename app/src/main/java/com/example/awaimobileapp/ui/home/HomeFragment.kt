package com.example.awaimobileapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentHomeBinding
import com.example.awaimobileapp.model.SosModel
import com.example.awaimobileapp.ui.quiz.SosQuizFragment

class HomeFragment : Fragment() {

    private var controller: HomeController? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentHomeBinding.inflate(inflater, container, false)
        val view = HomeView(binding)
        controller = HomeController(SosModel(), view, onOpenQuiz = { openQuiz() })
        return view.root
    }

    private fun openQuiz() {
        parentFragmentManager.commit {
            replace(R.id.fragmentContainer, SosQuizFragment())
            addToBackStack(null)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        controller?.start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        controller?.stop()
        controller = null
    }
}