package tutorial

fun main() {
    nullableTypes()
    safeCall()
    elvisOperator()
    elvisWithEarlyReturn()
    smartCastAfterNullCheck()
    safeCast()
    nonNullAssertion()
}

private fun nullableTypes() {
    val required: String = "Kotlin"
    val optional: String? = null

    check(required.length == 6)
    check(optional == null)
}

private fun safeCall() {
    check(nameLength("Alex") == 4)
    check(nameLength(null) == null)
}

private fun nameLength(name: String?): Int? = name?.length

private fun elvisOperator() {
    check(displayName("Alex") == "Alex")
    check(displayName(null) == "Unknown")
}

private fun displayName(name: String?): String = name ?: "Unknown"

private fun elvisWithEarlyReturn() {
    check(requiredLength("Alex") == 4)
    check(requiredLength(null) == 0)
}

private fun requiredLength(name: String?): Int {
    val value = name ?: return 0
    return value.length
}

private fun smartCastAfterNullCheck() {
    check(checkedLength("Alex") == 4)
    check(checkedLength(null) == 0)
}

private fun checkedLength(name: String?): Int {
    if (name == null) return 0
    return name.length
}

private fun safeCast() {
    val value: Any = 42
    val name = value as? String

    check(name == null)
}

private fun nonNullAssertion() {
    check(unsafeLength("Alex") == 4)

    // !! переносит проверку на runtime. Лучше использовать ?. или ?:.
    check(runCatching { unsafeLength(null) }.exceptionOrNull() is NullPointerException)
}

private fun unsafeLength(name: String?): Int = name!!.length
