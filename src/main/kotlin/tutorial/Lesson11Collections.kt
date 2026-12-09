package tutorial

fun main() {
    readOnlyAndMutableCollections()
    setsAndMaps()
    filterAndMap()
    flatMap()
    groupingAndIndexing()
    foldAndReduce()
    searchingAndSorting()
    filterNotNull()
    lazySequence()
}

private fun readOnlyAndMutableCollections() {
    val mutable = mutableListOf("Alex")
    val readOnly: List<String> = mutable
    mutable.add("Sam")

    // Read-only интерфейс не гарантирует неизменяемость объекта.
    check(readOnly == listOf("Alex", "Sam"))
}

private fun setsAndMaps() {
    val names = setOf("Alex", "Alex", "Sam")
    val nameById = mapOf(1 to "Alex", 2 to "Sam")

    check(names.size == 2)
    check(nameById[1] == "Alex")
    check(nameById[3] == null)
    check(nameById.getOrElse(3) { "Unknown" } == "Unknown")
}

private fun filterAndMap() {
    val names = listOf("Alex", "Sam", "Anna")
    val result = names
        .filter { it.startsWith("A") }
        .map { it.uppercase() }

    check(result == listOf("ALEX", "ANNA"))
}

private fun flatMap() {
    val groups = listOf(listOf(1, 2), listOf(3, 4))

    check(groups.flatMap { it } == listOf(1, 2, 3, 4))
}

private fun groupingAndIndexing() {
    val words = listOf("cat", "dog", "bird")
    val wordsByLength = words.groupBy { it.length }
    val wordByInitial = words.associateBy { it.first() }

    check(wordsByLength[3] == listOf("cat", "dog"))
    check(wordByInitial['b'] == "bird")
}

private fun foldAndReduce() {
    val values = listOf(1, 2, 3)

    check(values.fold(10) { sum, value -> sum + value } == 16)
    check(values.reduce { sum, value -> sum + value } == 6)
}

private fun searchingAndSorting() {
    val names = listOf("Anna", "Sam", "Alex")

    check(names.any { it.startsWith("S") })
    check(names.firstOrNull { it.length == 3 } == "Sam")
    check(names.sortedBy { it.length } == listOf("Sam", "Anna", "Alex"))
}

private fun filterNotNull() {
    val names = listOf("Alex", null, "Sam")

    check(names.filterNotNull() == listOf("Alex", "Sam"))
}

private fun lazySequence() {
    var visited = 0
    val sequence = (1..100).asSequence().map {
        visited++
        it * 2
    }

    check(visited == 0)
    check(sequence.take(2).toList() == listOf(2, 4))
    check(visited == 2) // Вычисляются только необходимые элементы.
}
