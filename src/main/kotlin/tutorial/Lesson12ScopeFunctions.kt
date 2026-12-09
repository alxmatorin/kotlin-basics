package tutorial

fun main() {
    letReturnsResult()
    runReturnsResult()
    withReturnsResult()
    applyReturnsReceiver()
    alsoReturnsReceiver()
}

private fun letReturnsResult() {
    val name = " Alex "
    val length = name.let { it.trim().length }

    check(length == 4)
}

private fun runReturnsResult() {
    val result = StringBuilder().run {
        append("Hello")
        append(" Kotlin")
        toString()
    }

    check(result == "Hello Kotlin")
}

private fun withReturnsResult() {
    val text = StringBuilder("Kotlin")
    val result = with(text) {
        append(" JVM")
        toString()
    }

    check(result == "Kotlin JVM")
}

private fun applyReturnsReceiver() {
    val builder = StringBuilder()
    val result = builder.apply {
        append("Kotlin")
    }

    check(result === builder)
    check(result.toString() == "Kotlin")
}

private fun alsoReturnsReceiver() {
    val names = mutableListOf("Alex")
    val result = names.also { it.add("Sam") }

    check(result === names)
    check(result == listOf("Alex", "Sam"))
}
