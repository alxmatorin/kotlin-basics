package tutorial

import kotlin.properties.Delegates.observable

fun main() {
    interfaceDelegation()
    lazyProperty()
    observableProperty()
}

private fun interfaceDelegation() {
    val service = NamedMessageService(DefaultMessageService(), "email")

    check(service.message() == "Hello")
    check(service.name == "email")
}

private interface MessageService {
    fun message(): String
}

private class DefaultMessageService : MessageService {
    override fun message(): String = "Hello"
}

private class NamedMessageService(delegate: MessageService, val name: String) :
    MessageService by delegate

private fun lazyProperty() {
    var initializations = 0
    val value by lazy {
        initializations++
        "Kotlin"
    }

    check(initializations == 0)
    check(value == "Kotlin")
    check(value == "Kotlin")
    check(initializations == 1)
}

private fun observableProperty() {
    val changes = mutableListOf<String>()
    var name by observable("Alex") { _, old, new ->
        changes.add("$old -> $new")
    }

    name = "Sam"

    check(name == "Sam")
    check(changes == listOf("Alex -> Sam"))
}
