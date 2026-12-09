package tutorial

fun main() {
    genericClass()
    genericFunction()
    genericReceiverFunction()
    upperBound()
    covariance()
    contravariance()
    useSiteVariance()
    starProjection()
}

private fun genericClass() {
    val box = Box("Kotlin")

    check(box.value == "Kotlin")
}

private class Box<T>(val value: T)

private fun genericFunction() {
    check(repeatValue("Kotlin") == listOf("Kotlin", "Kotlin"))
    check(repeatValue(1) == listOf(1, 1))
}

private fun <T> repeatValue(value: T): List<T> = listOf(value, value)

private fun genericReceiverFunction() {
    check(withReceiver("Kotlin") { length } == 6)
    check(withReceiver(21) { this * 2 } == 42)
}

private fun <T, R> withReceiver(receiver: T, block: T.() -> R): R =
    receiver.block()

private fun upperBound() {
    check(greater(3, 5) == 5)
    check(greater("Go", "Java") == "Java")
}

private fun <T : Comparable<T>> greater(left: T, right: T): T =
    if (left >= right) left else right

private fun covariance() {
    val strings: Producer<String> = Producer { "Kotlin" }
    val objects: Producer<Any> = strings

    check(objects.produce() == "Kotlin")
}

// out T — тип только производится (аналог ? extends T).
private fun interface Producer<out T> {
    fun produce(): T
}

private fun contravariance() {
    val received = mutableListOf<Any>()
    val objects: Consumer<Any> = Consumer { received.add(it) }
    val strings: Consumer<String> = objects

    strings.consume("Kotlin")

    check(received.single() == "Kotlin")
}

// in T — тип только принимается (аналог ? super T).
private fun interface Consumer<in T> {
    fun consume(value: T)
}

private fun useSiteVariance() {
    val numbers: MutableList<Int> = mutableListOf(1, 2)
    val projected: MutableList<out Number> = numbers

    check(projected.first() == 1)
    // projected.add(3) не компилируется: тип элемента неизвестен.
}

private fun starProjection() {
    val unknown: List<*> = listOf(1, "Kotlin")
    val first: Any? = unknown.first()

    check(first == 1)
}
