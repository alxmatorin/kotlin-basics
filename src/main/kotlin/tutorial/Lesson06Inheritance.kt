package tutorial

fun main() {
    openClassAndOverride()
    abstractClass()
    interfaceWithDefaultImplementation()
    functionalInterface()
}

private fun openClassAndOverride() {
    val animal: Animal = Dog()

    check(animal.sound() == "woof")
}

// Классы и методы по умолчанию final.
private open class Animal {
    open fun sound(): String = "unknown"
}

private class Dog : Animal() {
    override fun sound(): String = "woof"
}

private fun abstractClass() {
    val shape: Shape = Square(4)

    check(shape.area == 16)
}

private abstract class Shape {
    abstract val area: Int
}

private class Square(private val side: Int) : Shape() {
    override val area: Int
        get() = side * side
}

private fun interfaceWithDefaultImplementation() {
    val service: NamedService = EmailService()

    check(service.description() == "Service: email")
}

private interface NamedService {
    val name: String

    fun description(): String = "Service: $name"
}

private class EmailService : NamedService {
    override val name = "email"
}

private fun functionalInterface() {
    val validator = Validator { it.isNotBlank() }

    check(validator.isValid("Kotlin"))
}

private fun interface Validator {
    fun isValid(value: String): Boolean
}
