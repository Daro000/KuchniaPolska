package com.example.kuchniapolska.model



data class Order(
    val personOrders: MutableList<PersonOrder> = mutableListOf()
) {
    fun getTotalPrice(): Double {
        return personOrders.sumOf { it.getTotalPrice() }
    }

    fun addPersonOrder(personOrder: PersonOrder) {
        personOrders.add(personOrder)
    }

    fun clear() {
        personOrders.clear()
    }
}