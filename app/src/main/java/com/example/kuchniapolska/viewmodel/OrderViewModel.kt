package com.example.kuchniapolska.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.kuchniapolska.model.MenuItem
import com.example.kuchniapolska.model.Order
import com.example.kuchniapolska.model.PersonOrder

class OrderViewModel : ViewModel() {

    private val _currentPersonOrder = MutableLiveData<PersonOrder>(PersonOrder())
    val currentPersonOrder: LiveData<PersonOrder> = _currentPersonOrder

    private val _allOrders = MutableLiveData<Order>(Order())
    val allOrders: LiveData<Order> = _allOrders

    private val _currentTotal = MutableLiveData<Double>(0.0)
    val currentTotal: LiveData<Double> = _currentTotal

    private val _allTotal = MutableLiveData<Double>(0.0)
    val allTotal: LiveData<Double> = _allTotal

    fun addSoup(soup: MenuItem?) {
        _currentPersonOrder.value = _currentPersonOrder.value?.copy(soup = soup)
        updateCurrentTotal()
    }

    fun addMainDish(dish: MenuItem?) {
        _currentPersonOrder.value = _currentPersonOrder.value?.copy(mainDish = dish)
        updateCurrentTotal()
    }

    fun addDrink(drink: MenuItem?) {
        _currentPersonOrder.value = _currentPersonOrder.value?.copy(drink = drink)
        updateCurrentTotal()
    }

    fun addIngredient(ingredient: MenuItem?) {
        ingredient?.let {
            _currentPersonOrder.value?.customIngredients?.add(it)
            _currentPersonOrder.value = _currentPersonOrder.value
            updateCurrentTotal()
        }
    }

    fun confirmCurrentOrder() {
        _currentPersonOrder.value?.let { order ->
            _allOrders.value?.addPersonOrder(order)
            _allOrders.value = _allOrders.value
            updateAllTotal()
            clearCurrentOrder()
        }
    }

    fun clearCurrentOrder() {
        _currentPersonOrder.value = PersonOrder()
        _currentTotal.value = 0.0
    }

    fun clearAllOrders() {
        _allOrders.value?.clear()
        _allOrders.value = _allOrders.value
        clearCurrentOrder()
        _allTotal.value = 0.0
    }

    private fun updateCurrentTotal() {
        _currentTotal.value = _currentPersonOrder.value?.getTotalPrice() ?: 0.0
    }

    private fun updateAllTotal() {
        _allTotal.value = _allOrders.value?.getTotalPrice() ?: 0.0
    }
}