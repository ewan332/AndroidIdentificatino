package com.example.tp_3

import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.tp_3.databinding.FragmentHomeBinding


class FragmentHome : Fragment(R.layout.fragment__home) {
    private lateinit var binding: FragmentHomeBinding
    private val regexEmail = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentHomeBinding.bind(view)
        binding.buttonConnexion.setOnClickListener {
            var email = binding.editTextEmailAddress.text.toString().lowercase()
            var mdp = binding.editTextMotDePasse.text.toString().lowercase()
            var mailvide = TextUtils.isEmpty(email)
            var mdpvide = TextUtils.isEmpty(mdp)
            var ismailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
            var formeBonne = true

                if(mailvide){
                    binding.editTextEmailAddress.setError("Email est vide")
                    formeBonne = false
                    Toast.makeText(context, "Veuillez mettre un email", Toast.LENGTH_LONG).show()
                }
                if (!regexEmail.matches(email)) {
                    binding.editTextEmailAddress.setError("E-mail no valid")
                    Toast.makeText(context, "Le format du mail n'est pas valide", Toast.LENGTH_LONG).show()
                    formeBonne = false
                }
                if(mdpvide){
                    binding.editTextMotDePasse.setError("mot de passe error")
                    Toast.makeText(context, "Veuillez rentrer votre mot de passe", Toast.LENGTH_LONG).show()
                    formeBonne = false
                }
                if(formeBonne){
                    findNavController().navigate(R.id.action_fragment_Home2_to_fragment_Connected2)
                }


        }
    }
}