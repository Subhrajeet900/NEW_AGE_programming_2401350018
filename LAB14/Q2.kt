fun main() {
    println("--- Scenario 1: Nullable and Non-Nullable Types ---")

    val nonNullableText: String = "Hello Kotlin"
    println("Non-nullable variable: $nonNullableText")

    var nullableText: String? = "Subhrajeet"
    println("Nullable variable with value: $nullableText")
    nullableText = null
    println("Nullable variable with null: $nullableText")
    println("Note: Non-nullable types cannot hold null and prevent NullPointerException at compile-time.")

    println("\n--- Scenario 2: Safe Call Operator (?.) ---")

    val city: String? = null
    println("Safe call on null: ${city?.length}")

    val country: String? = "India"
    println("Safe call on non-null: ${country?.uppercase()}")

    println("\n--- Scenario 3: Elvis Operator (?:) ---")

    val inputName: String? = null
    val finalName = inputName ?: "Default User"
    println("Elvis operator with null value: $finalName")

    val existingName: String? = "Subhrajeet"
    val welcomeName = existingName ?: "Default User"
    println("Elvis operator with non-null value: $welcomeName")

    println("\n--- Scenario 4: Force-Unwrap (!!) and Try-Catch ---")

    val nullValue: String? = null
    try {
        val length = nullValue!!.length
        println("Length is: $length")
    } catch (e: NullPointerException) {
        println("Caught NullPointerException successfully using try-catch!")
    }
}
