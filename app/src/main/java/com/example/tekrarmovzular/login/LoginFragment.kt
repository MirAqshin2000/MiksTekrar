package com.example.tekrarmovzular.login

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.tekrarmovzular.R
import com.example.tekrarmovzular.databinding.FragmentLoginBinding
import com.example.tekrarmovzular.util.gone
import com.example.tekrarmovzular.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : Fragment() {
    private lateinit var binding: FragmentLoginBinding

    private val viewModel: LoginViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLoginBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeData()

        binding.button.setOnClickListener {
            login()


        }


        binding.button2register.setOnClickListener {
register()
        }
    }

        private fun register() {
            val email = binding.editTextEmail.text.toString().trim()
            val password = binding.editTextSifre.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
viewModel.registerUser(email,password)
            } else {
                Toast.makeText(requireContext(), "Boş alanları doldurunuz", Toast.LENGTH_SHORT)
                    .show()
            }

        }


    private fun login(){
        val email=binding.editTextEmail.text.toString().trim()
        val password=binding.editTextSifre.text.toString().trim()

        if (email.isNotEmpty() && password.isNotEmpty()){
            viewModel.loginUser(email,password)
        }
        else{
            Toast.makeText(requireContext(),"Boş alanları doldurunuz",Toast.LENGTH_SHORT).show()
        }
    }

    private fun observeData(){
        viewModel.isSucces.observe(viewLifecycleOwner){

            setLoginUser()

            if (it)   Toast.makeText(requireContext(),"Giriş Başarılı",Toast.LENGTH_SHORT).show()

            findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
        }
        viewModel.isError.observe(viewLifecycleOwner){

            Toast.makeText(requireContext(),it,Toast.LENGTH_SHORT).show()
        }
        viewModel.isLoading.observe(viewLifecycleOwner){

            if (it) binding.animationView.visible()

            else{
         binding.animationView.gone()
            }

            }

    }

    private fun setLoginUser(){

      val sp= requireContext().getSharedPreferences("login",Context.MODE_PRIVATE)

        sp.edit().putBoolean("login",true).apply()
    }


}