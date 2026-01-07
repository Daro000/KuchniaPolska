import com.example.kuchniapolska.model.MenuItem

data class PersonOrder(
    var soup: MenuItem? = null,
    var mainDish: MenuItem? = null,
    var drink: MenuItem? = null,
    val customIngredients: MutableList<MenuItem> = mutableListOf()
) {
    fun getTotalPrice(): Double {
        val basePrice = (soup?.price ?: 0.0) +
                (mainDish?.price ?: 0.0) +
                (drink?.price ?: 0.0)
        val ingredientsPrice = customIngredients.sumOf { it.price }
        return basePrice + ingredientsPrice
    }
}