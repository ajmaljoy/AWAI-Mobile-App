package com.example.awaimobileapp.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var controller: ProfileController? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentProfileBinding.inflate(inflater, container, false)
        val view = ProfileView(binding)
        controller = ProfileController(
            view = view,
            onOpenChild = { open(ChildFragment()) },
            onOpenGuardian = { open(GuardianFragment()) }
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

    private fun open(fragment: Fragment) {
        parentFragmentManager.commit {
            replace(R.id.fragmentContainer, fragment)
            addToBackStack(null)
        }
    }
}