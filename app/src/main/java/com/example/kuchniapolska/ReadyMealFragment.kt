package com.example.kuchniapolska

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.kuchniapolska.databinding.FragmentReadyMealBinding
import com.example.kuchniapolska.model.MenuItem
import com.example.kuchniapolska.model.MenuCategory
import com.example.kuchniapolska.viewmodel.OrderViewModel

class ReadyMealFragment : Fragment() {

    private var _binding: FragmentReadyMealBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: OrderViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReadyMealBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnConfirm.setOnClickListener {
            // Pobierz wybraną zupę
            val soup = when (binding.rgSoups.checkedRadioButtonId) {
                R.id.rb_soup_rosol -> MenuItem("Rosół", 8.0, MenuCategory.SOUP)
                R.id.rb_soup_zurek -> MenuItem("Żurek", 10.0, MenuCategory.SOUP)
                else -> null
            }

            // Pobierz wybrane danie główne
            val mainDish = when (binding.rgMainDishes.checkedRadioButtonId) {
                R.id.rb_main_schabowy -> MenuItem("Schabowy z ziemniakami", 25.0, MenuCategory.MAIN_DISH)
                R.id.rb_main_pierogi -> MenuItem("Pierogi ruskie", 20.0, MenuCategory.MAIN_DISH)
                else -> null
            }

            // Pobierz wybrany napój
            val drink = when (binding.rgDrinks.checkedRadioButtonId) {
                R.id.rb_drink_kompot -> MenuItem("Kompot", 5.0, MenuCategory.DRINK)
                R.id.rb_drink_woda -> MenuItem("Woda", 4.0, MenuCategory.DRINK)
                else -> null
            }

            // Dodaj do ViewModelu
            sharedViewModel.addSoup(soup)
            sharedViewModel.addMainDish(mainDish)
            sharedViewModel.addDrink(drink)
            sharedViewModel.confirmCurrentOrder()

            Toast.makeText(requireContext(), "Dodano zamówienie!", Toast.LENGTH_SHORT).show()

            findNavController().navigate(R.id.action_readyMeal_to_summary)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}