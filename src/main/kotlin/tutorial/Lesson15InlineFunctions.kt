package tutorial

fun main() {
    inlineFunction()
    reifiedTypeParameter()
    nonLocalReturn()
}

private fun inlineFunction() {
    var calls = 0

    twice { calls++ }

    check(calls == 2)
}

// Тело функции и лямбды подставляется в место вызова компилятором.
private inline fun twice(action: () -> Unit) {
    action()
    action()
}

private fun reifiedTypeParameter() {
    check(isOfType<String>("Kotlin"))
    check(!isOfType<Int>("Kotlin"))
}

// reified позволяет использовать T без передачи Class<T>.
private inline fun <reified T> isOfType(value: Any): Boolean = value is T

private fun nonLocalReturn() {
    check(containsNegative(listOf(1, -2, 3)))
    check(!containsNegative(listOf(1, 2, 3)))
}

private fun containsNegative(numbers: List<Int>): Boolean {
    numbers.forEach {
        if (it < 0) return true // Возврат из функции containsNegative.
    }
    return false
}
