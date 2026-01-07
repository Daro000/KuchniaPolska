package com.example.kuchniapolska

import OrderViewModel
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.kuchniapolska.databinding.FragmentTotalBarBinding
import com.example.kuchniapolska.viewmodel.OrderViewModel

class TotalBarFragment : Fragment() {

    private var _binding: FragmentTotalBarBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: OrderViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTotalBarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Obserwujemy dane z ViewModelu
        sharedViewModel.currentTotal.observe(viewLifecycleOwner) { total ->
            binding.tvCurrentTotal.text = String.format("%.2f zł", total)
        }

        sharedViewModel.allTotal.observe(viewLifecycleOwner) { total ->
            binding.tvAllTotal.text = String.format("%.2f zł", total)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}