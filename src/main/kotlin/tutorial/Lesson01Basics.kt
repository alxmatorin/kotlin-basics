package tutorial

fun main() {
    variablesAndTypeInference()
    numericTypes()
    stringTemplates()
    multilineStrings()
    structuralAndReferentialEquality()
    arrays()
}

private fun variablesAndTypeInference() {
    val name = "Alex" // val — неизменяемая ссылка, аналог final в Java.
    var age: Int = 30
    age++

    check(name == "Alex")
    check(age == 31)
}

private fun numericTypes() {
    val count = 42
    val longCount: Long = count.toLong() // Нет неявного преобразования Int в Long.
    val price = 12.5
    val ratio = 0.5f

    check(longCount == 42L)
    check(price + ratio == 13.0)
}

private fun stringTemplates() {
    val name = "Alex"

    check("Hello, $name!" == "Hello, Alex!")
    check("Length: ${name.length}" == "Length: 4")
}

private fun multilineStrings() {
    val text = """
        Kotlin
        Java
    """.trimIndent()

    check(text == "Kotlin\nJava")
}

private fun structuralAndReferentialEquality() {
    val first = String(charArrayOf('a', 'b'))
    val second = String(charArrayOf('a', 'b'))
    val alias = first

    check(first == second) // equals()
    check(first !== second) // Сравнение ссылок.
    check(first === alias)
}

private fun arrays() {
    val names = arrayOf("Alex", "Sam")
    val numbers = intArrayOf(1, 2, 3) // int[] без boxing.

    names[0] = "Kate"
    numbers[1] = 5

    check(names.contentEquals(arrayOf("Kate", "Sam")))
    check(numbers.contentEquals(intArrayOf(1, 5, 3)))
}
