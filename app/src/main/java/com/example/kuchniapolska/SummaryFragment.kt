package com.example.kuchniapolska

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.kuchniapolska.databinding.FragmentSummaryBinding
import com.example.kuchniapolska.viewmodel.OrderViewModel

class SummaryFragment : Fragment() {

    private var _binding: FragmentSummaryBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: OrderViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSummaryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedViewModel.allOrders.observe(viewLifecycleOwner) { order ->
            displayOrders(order.personOrders.size)
        }

        sharedViewModel.allTotal.observe(viewLifecycleOwner) { total ->
            binding.tvTotalPrice.text = String.format("Suma: %.2f zł", total)
        }

        binding.btnNewOrder.setOnClickListener {
            findNavController().navigate(R.id.action_summary_to_menuChoice)
        }

        binding.btnFinish.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Zamówienie złożone! Dziękujemy!",
                Toast.LENGTH_LONG
            ).show()

            sharedViewModel.clearAllOrders()
            findNavController().navigate(R.id.startFragment)
        }

        binding.btnClearAll.setOnClickListener {
            sharedViewModel.clearAllOrders()
            Toast.makeText(requireContext(), "Wyczyszczono wszystkie zamówienia", Toast.LENGTH_SHORT).show()
        }
    }

    private fun displayOrders(count: Int) {
        if (count == 0) {
            binding.tvOrdersList.text = "Brak zamówień"
        } else {
            binding.tvOrdersList.text = "Liczba zamówień: $count"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}