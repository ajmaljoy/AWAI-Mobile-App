package com.example.awaimobileapp.ui.people

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.awaimobileapp.databinding.FragmentPersonFormBinding
import com.example.awaimobileapp.model.PeopleModel

class PersonFormFragment : Fragment() {

    private var controller: PersonFormController? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentPersonFormBinding.inflate(inflater, container, false)
        val view = PersonFormView(binding)
        val rawId = requireArguments().getLong(ARG_ID, -1L)
        controller = PersonFormController(
            model = PeopleModel.get(requireContext()),
            view = view,
            personId = if (rawId >= 0L) rawId else null,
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

    companion object {
        private const val ARG_ID = "person_id"

        fun newInstance(personId: Long?): PersonFormFragment {
            return PersonFormFragment().apply {
                arguments = Bundle().apply { putLong(ARG_ID, personId ?: -1L) }
            }
        }
    }
}