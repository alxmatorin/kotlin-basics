package tutorial

fun main() {
    extensionFunction()
    extensionProperty()
    nullableReceiver()
    staticResolution()
}

private fun extensionFunction() {
    check("Alex".exclaim() == "Alex!")
}

private fun extensionProperty() {
    check("Kotlin".initial == 'K')
}

private fun nullableReceiver() {
    val name: String? = null

    check(name.orUnknown() == "Unknown")
}

private fun staticResolution() {
    val document: Document = Invoice()
    val invoice = Invoice()

    // В отличие от override, extension выбирается по объявленному типу.
    check(document.label() == "document")
    check(invoice.label() == "invoice")
}

private fun String.exclaim(): String = "$this!"

private val String.initial: Char
    get() = first()

private fun String?.orUnknown(): String = this ?: "Unknown"

private open class Document

private class Invoice : Document()

private fun Document.label(): String = "document"

private fun Invoice.label(): String = "invoice"
