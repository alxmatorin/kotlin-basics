# Kotlin для Java-разработчиков

Короткие независимые примеры Kotlin/JVM. Каждый урок содержит один `main()`
и небольшие функции, демонстрирующие синтаксические конструкции.
Стандартная функция `check` проверяет результат без тестовых зависимостей.
Все примеры написаны на Kotlin; последний урок использует стандартные API JDK.

## Порядок изучения

Все уроки находятся в [src/main/kotlin/tutorial](src/main/kotlin/tutorial).

| № | Урок | Темы |
|---|---|---|
| 01 | [Basics](src/main/kotlin/tutorial/Lesson01Basics.kt) | `val`, `var`, типы, строки, равенство, массивы |
| 02 | [Control Flow](src/main/kotlin/tutorial/Lesson02ControlFlow.kt) | `if`, `when`, диапазоны, циклы, метки, smart casts, `try` |
| 03 | [Functions](src/main/kotlin/tutorial/Lesson03Functions.kt) | Функции, аргументы по умолчанию, `vararg`, локальные и top-level функции |
| 04 | [Null Safety](src/main/kotlin/tutorial/Lesson04NullSafety.kt) | `?`, `?.`, `?:`, `as?`, `!!` |
| 05 | [Classes](src/main/kotlin/tutorial/Lesson05Classes.kt) | Конструкторы, свойства, getter/setter, `init`, `lateinit` |
| 06 | [Inheritance](src/main/kotlin/tutorial/Lesson06Inheritance.kt) | `open`, `override`, абстрактные классы, интерфейсы |
| 07 | [Data Types](src/main/kotlin/tutorial/Lesson07DataTypes.kt) | Data class, destructuring, enum, sealed, value class, typealias |
| 08 | [Objects](src/main/kotlin/tutorial/Lesson08Objects.kt) | Singleton, companion, анонимные, вложенные и inner-классы |
| 09 | [Lambdas](src/main/kotlin/tutorial/Lesson09Lambdas.kt) | Функциональные типы, лямбды с receiver, ссылки, замыкания, метки |
| 10 | [Extensions](src/main/kotlin/tutorial/Lesson10Extensions.kt) | Extension-функции и свойства, nullable receiver |
| 11 | [Collections](src/main/kotlin/tutorial/Lesson11Collections.kt) | Коллекции, преобразования, группировка, Sequence |
| 12 | [Scope Functions](src/main/kotlin/tutorial/Lesson12ScopeFunctions.kt) | `let`, `run`, `with`, `apply`, `also` |
| 13 | [Generics](src/main/kotlin/tutorial/Lesson13Generics.kt) | Обобщённые функции, `T.() -> R`, ограничения типов, `in`, `out`, star projection |
| 14 | [Delegation](src/main/kotlin/tutorial/Lesson14Delegation.kt) | `by`, `lazy`, `observable` |
| 15 | [Inline Functions](src/main/kotlin/tutorial/Lesson15InlineFunctions.kt) | `inline`, `reified`, нелокальный возврат ||

## Запуск

В IntelliJ IDEA откройте файл урока и запустите его `main()`.
Все примеры урока выполнятся по порядку; если проверка не пройдёт,
`check` выбросит исключение. Успешное выполнение не требует вывода в консоль.

Для сборки всех уроков:

```bash
mvn compile
```

Пример запуска из терминала (macOS/Linux):

```bash
java -cp "target/classes:$HOME/.m2/repository/org/jetbrains/kotlin/kotlin-stdlib/2.4.21/kotlin-stdlib-2.4.21.jar" tutorial.Lesson04NullSafetyKt
```

Корутины и DSL намеренно не включены: их удобно изучать после знакомства
с основным синтаксисом.
