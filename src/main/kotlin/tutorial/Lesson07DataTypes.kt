package tutorial

import tutorial.OrderStatus.PAID

fun main() {
    dataClassEqualityAndCopy()
    destructuring()
    shallowCopy()
    enumClass()
    sealedTypes()
    valueClass()
    typeAlias()
}

private fun dataClassEqualityAndCopy() {
    val user = User(1, "Alex")
    val renamed = user.copy(name = "Sam")

    check(user == User(1, "Alex"))
    check(renamed == User(1, "Sam"))
}

private fun destructuring() {
    val (id, name) = User(1, "Alex")

    check(id == 1)
    check(name == "Alex")
}

private fun shallowCopy() {
    val team = Team(mutableListOf("Alex"))
    val copy = team.copy()

    // copy() не копирует вложенные объекты.
    check(copy.members === team.members)
}

private data class Team(val members: MutableList<String>)

private fun enumClass() {
    val status = enumValueOf<OrderStatus>("PAID")

    check(status == PAID)
    check(status.completed)
    check(enumValues<OrderStatus>().size == 2)
}

private fun sealedTypes() {
    check(describe(Loaded("Kotlin")) == "Loaded: Kotlin")
    check(describe(Missing) == "Not found")
}

private fun describe(result: LoadResult): String = when (result) {
    is Loaded -> "Loaded: ${result.value}"
    Missing -> "Not found"
} // Компилятор проверяет полноту when, else не нужен.

private sealed interface LoadResult

private data class Loaded(val value: String) : LoadResult

private data object Missing : LoadResult

private fun valueClass() {
    val userId = UserId(42)

    check(userId.value == 42L)
    // UserId — отдельный тип, а не псевдоним Long.
}

@JvmInline
private value class UserId(val value: Long)

private fun typeAlias() {
    val id: ExternalId = "42"
    val text: String = id

    check(text == "42")
}

private data class User(val id: Int, val name: String)

private enum class OrderStatus(val completed: Boolean) {
    NEW(false),
    PAID(true)
}

private typealias ExternalId = String
