data class Product(val name: String, val price: Double)

fun main() {
    val products = listOf(
        Product("Pen", 20.0),
        Product("Book", 150.0),
        Product("Bag", 600.0),
        Product("Bottle", 120.0)
    )

    val costlyNames = products.filter { it.price > 100 }.map { it.name }
    println("Products costing more than 100: $costlyNames")

    val sortedNames = products.sortedBy { it.price }.map { it.name }
    println("Sorted by price: $sortedNames")

    val totalPrice = products.sumOf { it.price }
    println("Total price: $totalPrice")

    val mostExpensive = products.maxByOrNull { it.price }
    println("Most expensive product: ${mostExpensive?.name}")

    val discount = { p: Double -> p * 0.9 }
    val discountedPrices = products.map { discount(it.price) }
    println("Discounted prices: $discountedPrices")
}
