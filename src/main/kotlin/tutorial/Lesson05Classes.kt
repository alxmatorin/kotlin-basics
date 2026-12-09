package tutorial

fun main() {
    primaryConstructorAndProperties()
    secondaryConstructorAndInit()
    computedProperty()
    customSetterAndBackingField()
    privateSetter()
    lateInitialization()
}

private fun primaryConstructorAndProperties() {
    val person = Person("Alex", 30)
    person.age++

    check(person.name == "Alex")
    check(person.age == 31)
}

private class Person(val name: String, var age: Int)

private fun secondaryConstructorAndInit() {
    val rectangle = Rectangle(4)

    check(rectangle.height == 4)
    check(runCatching { Rectangle(-1) }.exceptionOrNull() is IllegalArgumentException)
}

private class Rectangle(val width: Int, val height: Int) {
    constructor(side: Int) : this(side, side)

    init {
        require(width > 0 && height > 0)
    }
}

private fun computedProperty() {
    val rectangle = Area(3, 4)

    check(rectangle.value == 12)
}

private class Area(private val width: Int, private val height: Int) {
    val value: Int
        get() = width * height
}

private fun customSetterAndBackingField() {
    val account = Account()
    account.name = "  Alex  "

    check(account.name == "Alex")
}

private class Account {
    var name: String = ""
        set(value) {
            field = value.trim()
        }
}

private fun privateSetter() {
    val counter = Counter()
    counter.increment()

    check(counter.value == 1)
}

private class Counter {
    var value: Int = 0
        private set

    fun increment() {
        value++
    }
}

private fun lateInitialization() {
    val connection = Connection()

    check(runCatching { connection.address }.exceptionOrNull() is UninitializedPropertyAccessException)

    connection.address = "localhost"
    check(connection.address == "localhost")
}

private class Connection {
    lateinit var address: String
}
