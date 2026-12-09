package tutorial

fun main() {
    expressionBody()
    blockBody()
    defaultAndNamedArguments()
    variableArguments()
    localFunction()
    topLevelFunction()
    preconditions()
}

private fun expressionBody() {
    check(double(3) == 6)
}

private fun double(number: Int): Int = number * 2

private fun blockBody() {
    check(rectangleArea(3, 4) == 12)
}

private fun rectangleArea(width: Int, height: Int): Int {
    require(width > 0 && height > 0)
    return width * height
}

private fun defaultAndNamedArguments() {
    check(greeting("Alex") == "Hello, Alex!")
    check(greeting(prefix = "Hi", name = "Alex") == "Hi, Alex!")
}

private fun greeting(name: String, prefix: String = "Hello"): String =
    "$prefix, $name!"

private fun variableArguments() {
    val numbers = intArrayOf(1, 2, 3)

    check(total(1, 2, 3) == 6)
    check(total(*numbers, 4) == 10) // Spread operator.
}

private fun total(vararg numbers: Int): Int = numbers.sum()

private fun localFunction() {
    fun square(number: Int): Int = number * number

    check(square(3) == 9)
}

private fun topLevelFunction() {
    check(half(20) == 10)
}

private fun preconditions() {
    check(runCatching { rectangleArea(-1, 4) }.exceptionOrNull() is IllegalArgumentException)
    check(runCatching { check(false) }.exceptionOrNull() is IllegalStateException)
}

// В Kotlin функции могут существовать вне класса.
private fun half(number: Int): Int = number / 2
