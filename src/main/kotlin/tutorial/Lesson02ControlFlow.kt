package tutorial

fun main() {
    ifExpression()
    whenExpression()
    whenWithoutSubject()
    ranges()
    forLoop()
    whileLoop()
    labeledBreak()
    smartCast()
    tryExpression()
}

private fun ifExpression() {
    val temperature = 25
    val description = if (temperature >= 20) "warm" else "cold"

    check(description == "warm")
}

private fun whenExpression() {
    val code = 201
    val description = when (code) {
        200, 201 -> "success"
        in 400..499 -> "client error"
        in 500..599 -> "server error"
        else -> "unknown"
    }

    check(description == "success")
}

private fun whenWithoutSubject() {
    val temperature = -5
    val description = when {
        temperature < 0 -> "freezing"
        temperature < 20 -> "cold"
        else -> "warm"
    }

    check(description == "freezing")
}

private fun ranges() {
    check(3 in 1..5)
    check(5 !in 1..<5)
    check((1..5 step 2).toList() == listOf(1, 3, 5))
    check((3 downTo 1).toList() == listOf(3, 2, 1))
}

private fun forLoop() {
    var sum = 0

    for (number in 1..3) {
        sum += number
    }

    check(sum == 6)
}

private fun whileLoop() {
    var count = 0

    while (count < 3) {
        count++
    }

    check(count == 3)
}

private fun labeledBreak() {
    var found = 0

    outer@ for (row in 1..3) {
        for (column in 1..3) {
            if (row * column == 4) {
                found = row
                break@outer
            }
        }
    }

    check(found == 2)
}

private fun smartCast() {
    val value: Any = "Kotlin"
    val length = if (value is String) {
        value.length // Явное приведение типа не требуется.
    } else {
        0
    }

    check(length == 6)
}

private fun tryExpression() {
    val text = "not a number"
    val number = try {
        text.toInt()
    } catch (e: NumberFormatException) {
        0
    }

    check(number == 0)
}
