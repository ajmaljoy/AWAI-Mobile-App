package com.example.awaimobileapp.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.awaimobileapp.databinding.FragmentChildBinding
import com.example.awaimobileapp.model.ProfileModel

class ChildFragment : Fragment() {

    private var controller: ChildController? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentChildBinding.inflate(inflater, container, false)
        val view = ChildView(binding)
        controller = ChildController(
            model = ProfileModel.get(requireContext()),
            view = view,
            onClose = { parentFragmentManager.popBackStack() }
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
}