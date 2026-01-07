package com.example.kuchniapolska

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.kuchniapolska.databinding.FragmentMenuChoiceBinding

class MenuChoiceFragment : Fragment() {

    private var _binding: FragmentMenuChoiceBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMenuChoiceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnReadyMeal.setOnClickListener {
            findNavController().navigate(R.id.action_menuChoice_to_readyMeal)
        }

        binding.btnCustomMeal.setOnClickListener {
            findNavController().navigate(R.id.action_menuChoice_to_customMeal)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}