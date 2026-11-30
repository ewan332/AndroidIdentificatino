package com.example.tp_3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.navigation.fragment.findNavController
import com.example.tp_3.databinding.FragmentConnectedBinding

class FragmentConnected : Fragment(R.layout.fragment__connected) {
    private lateinit var binding: FragmentConnectedBinding
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentConnectedBinding.bind(view)
        binding.buttonRetour.setOnClickListener {
            findNavController().navigate(R.id.action_fragment_Connected2_to_fragment_Home2)
        }


    }

}