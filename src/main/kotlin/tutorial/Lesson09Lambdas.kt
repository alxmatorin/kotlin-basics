package tutorial

fun main() {
    functionType()
    functionTypeWithReceiver()
    trailingLambdaAndImplicitParameter()
    higherOrderFunction()
    functionReference()
    closure()
    labeledReturn()
}

private fun functionType() {
    val sum: (Int, Int) -> Int = { left, right -> left + right }

    check(sum(2, 3) == 5)
}

private fun functionTypeWithReceiver() {
    // Receiver доступен внутри лямбды как this.
    val lengthOf: String.() -> Int = { this.length }
    val prefix: String.(Int) -> String = { size -> take(size) }

    check("Kotlin".lengthOf() == 6)
    check(lengthOf("Kotlin") == 6)
    check("Kotlin".prefix(3) == "Kot")
}

private fun trailingLambdaAndImplicitParameter() {
    val values = listOf(1, 2, 3)
    val doubled = values.map { it * 2 }

    check(doubled == listOf(2, 4, 6))
}

private fun higherOrderFunction() {
    val result = transform(5) { it * it }

    check(result == 25)
}

private fun transform(value: Int, operation: (Int) -> Int): Int =
    operation(value)

private fun functionReference() {
    val values = listOf("1", "2", "3")

    check(values.map(String::toInt) == listOf(1, 2, 3))
}

private fun closure() {
    var sum = 0
    val add: (Int) -> Unit = { sum += it }

    add(2)
    add(3)

    check(sum == 5)
}

private fun labeledReturn() {
    val visited = mutableListOf<Int>()

    listOf(1, 2, 3).forEach {
        if (it == 2) return@forEach // Выход только из текущей лямбды.
        visited.add(it)
    }

    check(visited == listOf(1, 3))
}
