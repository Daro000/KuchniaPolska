package com.example.kuchniapolska

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.kuchniapolska.databinding.FragmentCustomMealBinding
import com.example.kuchniapolska.model.MenuItem
import com.example.kuchniapolska.model.MenuCategory
import com.example.kuchniapolska.viewmodel.OrderViewModel

class CustomMealFragment : Fragment() {

    private var _binding: FragmentCustomMealBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: OrderViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCustomMealBinding.inflate(inflater, container, false)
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

            // Pobierz wybrane składniki
            val ingredients = mutableListOf<MenuItem>()

            if (binding.cbIngredientZiemniaki.isChecked) {
                ingredients.add(MenuItem("Ziemniaki", 5.0, MenuCategory.INGREDIENT))
            }
            if (binding.cbIngredientKapusta.isChecked) {
                ingredients.add(MenuItem("Kapusta", 4.0, MenuCategory.INGREDIENT))
            }
            if (binding.cbIngredientKasza.isChecked) {
                ingredients.add(MenuItem("Kasza gryczana", 6.0, MenuCategory.INGREDIENT))
            }
            if (binding.cbIngredientMieso.isChecked) {
                ingredients.add(MenuItem("Mięso", 12.0, MenuCategory.INGREDIENT))
            }
            if (binding.cbIngredientSalatka.isChecked) {
                ingredients.add(MenuItem("Sałatka", 7.0, MenuCategory.INGREDIENT))
            }

            // Pobierz wybrany napój
            val drink = when (binding.rgDrinks.checkedRadioButtonId) {
                R.id.rb_drink_kompot -> MenuItem("Kompot", 5.0, MenuCategory.DRINK)
                R.id.rb_drink_woda -> MenuItem("Woda", 4.0, MenuCategory.DRINK)
                else -> null
            }

            // Dodaj do ViewModelu
            sharedViewModel.addSoup(soup)

            // Dodaj składniki jako danie główne (pierwszy składnik)
            // lub dodaj je osobno
            for (ingredient in ingredients) {
                sharedViewModel.addIngredient(ingredient)
            }

            sharedViewModel.addDrink(drink)
            sharedViewModel.confirmCurrentOrder()

            Toast.makeText(requireContext(), "Dodano zamówienie!", Toast.LENGTH_SHORT).show()

            findNavController().navigate(R.id.action_customMeal_to_summary)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}