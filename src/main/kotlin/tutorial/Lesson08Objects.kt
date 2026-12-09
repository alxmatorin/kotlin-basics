package tutorial

import tutorial.Session.Companion.guest

fun main() {
    singleton()
    companionObject()
    objectExpression()
    nestedAndInnerClasses()
}

private fun singleton() {
    val first = DefaultSettings
    val second = DefaultSettings

    check(second === first)
    check(first.host == "localhost")
}

private object DefaultSettings {
    val host = "localhost"
}

private fun companionObject() {
    val session = guest()

    check(session.user == "Guest")
}

private fun objectExpression() {
    val listener = object : Listener {
        override fun message(): String = "ready"
    }

    check(listener.message() == "ready")
}

private interface Listener {
    fun message(): String
}

private fun nestedAndInnerClasses() {
    val nested = Container.Nested()
    val inner = Container("Kotlin").Inner()

    check(nested.message() == "nested")
    check(inner.message() == "Kotlin")
}

private class Container(private val value: String) {
    class Nested {
        fun message(): String = "nested"
    }

    inner class Inner {
        fun message(): String = value
    }
}

private class Session private constructor(val user: String) {
    companion object {
        fun guest(): Session = Session("Guest")
    }
}
