package com.example.kuchniapolska.model

data class MenuItem(
    val name: String,
    val price: Double,
    val category: MenuCategory
)

enum class MenuCategory {
    SOUP, MAIN_DISH, DRINK, INGREDIENT
}