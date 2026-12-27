package com.example.awaimobileapp.ui.people

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.FragmentPeopleBinding
import com.example.awaimobileapp.model.PeopleModel

class PeopleFragment : Fragment() {

    private var controller: PeopleController? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentPeopleBinding.inflate(inflater, container, false)
        val view = PeopleView(binding)
        controller = PeopleController(
            model = PeopleModel.get(requireContext()),
            view = view,
            onOpenForm = { personId -> openForm(personId) },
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
        controller?.stop()
        controller = null
    }

    private fun openForm(personId: Long?) {
        parentFragmentManager.commit {
            replace(R.id.fragmentContainer, PersonFormFragment.newInstance(personId))
            addToBackStack(null)
        }
    }

    private fun dial(phone: String) {
        try {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + Uri.encode(phone))))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(requireContext(), R.string.error_no_dialer, Toast.LENGTH_SHORT).show()
        }
    }
}