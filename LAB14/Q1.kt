data class Student(val name: String, val percentage: Double, val branch: String)

fun main() {
    println("--- Task 1: Collections Demonstration ---")

    val readOnlyList = listOf("Kotlin", "Java", "Python")
    println("Read-only List: $readOnlyList")
    println("List contains 'Java': ${readOnlyList.contains("Java")}")
    println("Element at index 0: ${readOnlyList.get(0)}")

    val mutableList = mutableListOf("Kotlin", "Java")
    mutableList.add("Python")
    mutableList.remove("Java")
    println("Mutable List after add and remove: $mutableList")
    println("Mutable List contains 'Python': ${mutableList.contains("Python")}")
    println("Mutable List element at index 1: ${mutableList.get(1)}")

    val readOnlySet = setOf(10, 20, 30)
    println("\nRead-only Set: $readOnlySet")
    println("Set contains 20: ${readOnlySet.contains(20)}")

    val mutableSet = mutableSetOf(10, 20, 30)
    mutableSet.add(40)
    mutableSet.remove(10)
    println("Mutable Set after add and remove: $mutableSet")
    println("Mutable Set contains 40: ${mutableSet.contains(40)}")

    val readOnlyMap = mapOf("A" to 100, "B" to 200)
    println("\nRead-only Map: $readOnlyMap")
    println("Map contains key 'A': ${readOnlyMap.containsKey("A")}")
    println("Value for key 'B': ${readOnlyMap.get("B")}")

    val mutableMap = mutableMapOf("A" to 100, "B" to 200)
    mutableMap.put("C", 300)
    mutableMap.remove("A")
    println("Mutable Map after put and remove: $mutableMap")
    println("Mutable Map contains key 'C': ${mutableMap.containsKey("C")}")
    println("Mutable Map value for key 'C': ${mutableMap.get("C")}")

    println("\n--- Task 2: Functional Transformations ---")

    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println("Original list: $numbers")

    val filteredList = numbers.filter { it % 2 == 0 }
    println("After filter (even numbers): $filteredList")

    val mappedList = filteredList.map { it * 10 }
    println("After map (multiply by 10): $mappedList")

    val reducedResult = mappedList.reduce { accumulator, element -> accumulator + element }
    println("After reduce (sum of elements): $reducedResult")

    println("\n--- Task 3: Sort Objects and GroupBy ---")

    val students = listOf(
        Student("Subhrajeet", 88.5, "CSE"),
        Student("Ankit", 75.0, "ECE"),
        Student("Rohan", 92.0, "CSE"),
        Student("Sneha", 81.0, "ECE")
    )

    println("Original Students:")
    for (student in students) {
        println("${student.name} - ${student.percentage}% - ${student.branch}")
    }

    val sortedStudents = students.sortedBy { it.percentage }
    println("\nStudents sorted by percentage:")
    for (student in sortedStudents) {
        println("${student.name} - ${student.percentage}% - ${student.branch}")
    }

    val groupedStudents = students.groupBy { it.branch }
    println("\nStudents grouped by branch:")
    for ((branch, list) in groupedStudents) {
        val names = list.map { it.name }
        println("$branch: $names")
    }
}
