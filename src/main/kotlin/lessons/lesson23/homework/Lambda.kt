package lessons.lesson23.homework

fun main() {
    //Проверки:
    //1.
    println(checkNumbers01(listOf(1, 3, 5, 6)))
    println(checkNumbers01(listOf(1, 3, 5, 7)))
    println(checkNumbers01(listOf()))

    //2.
    println(checkNumbers02(5831L))

    //3.
    println(listOf(1, 2, 3, 2, 4, 1, 1).checkNumbers03())
    println(listOf(5, 5, 5, 5).checkNumbers03())
    println(listOf(1, 2, 3, 4, 5).checkNumbers03())

}

//1. Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел этого списка.
//С помощью require проверь, что список не пустой.
//a) Создай аналогичную анонимную функцию.
//b) Создай аналогичное лямбда выражение с указанием типа.
//c) Создай лямбда выражение без указания типа.
//d) Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных (в том числе пустого).
fun checkNumbers01(list: List<Int>): Double {
    require(list.isNotEmpty()) { "Упс, список пуст!" }

    val evenNumbers = list.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел!" }

    return evenNumbers.average()
}

//анонимная функция
val checkTest01 = fun(list: List<Int>): Double {
    require(list.isNotEmpty()) { "Упс, список пуст!" }

    val evenNumbers = list.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел!" }

    return evenNumbers.average()
}

//лямбда с явным типом
val checkTest02: (List<Int>) -> Double = { list ->
    require(list.isNotEmpty()) { "Упс, список пуст!" }

    val evenNumbers = list.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел!" }

    evenNumbers.average()
}

//лямбда без явного типа
val checkTest03 = { list: List<Int> ->
    require(list.isNotEmpty()) { "Упс, список пуст!" }

    val evenNumbers = list.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел!" }

    evenNumbers.average()
}

//2. Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа.
//Сделай проверку, что входящее число больше нуля.
//Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
//a) Создай аналогичную анонимную функцию.
//b) Создай аналогичное лямбда выражение с указанием типа.
//c) Создай лямбда выражение без указания типа.
//d) Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
fun checkNumbers02(chislo: Long): Int {
    require(chislo > 0) { "Число должно быть больше нуля!" }
    return chislo.toString().map { it.digitToInt() }.sum()
}

//анонимная функция
val checkTest04 = fun(chislo: Long): Int {
    require(chislo > 0) { "Число должно быть больше нуля!" }
    return chislo.toString().map { it.digitToInt() }.sum()
}

//лямбда с явным типом
val checkTest05: (Long) -> Int = { chislo ->
    require(chislo > 0) { "Число должно быть больше нуля!" }
    chislo.toString().map { it.digitToInt() }.sum()
}

//лямбда без явного типа
val checkTest06 = { chislo: Long ->
    require(chislo > 0) { "Число должно быть больше нуля!" }
    chislo.toString().map { it.digitToInt() }.sum()
}

//3. Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел
//(встречающихся в списке более одного раза).
//a) Создай аналогичную анонимную функцию.
//b) Создай аналогичное лямбда выражение с указанием типа.
//c) Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
fun List<Int>.checkNumbers03(): Set<Int> {
    require(this.isNotEmpty()) { "Упс, список пуст!" }

    val duplicates = mutableSetOf<Int>()

    for (number in this) {
        if (this.count { it == number } > 1) {
            duplicates.add(number)
        }
    }
    return duplicates
}

//анонимная функция
val checkTest07 = fun(list: List<Int>): Set<Int> {
    require(list.isNotEmpty()) { "Упс, список пуст!" }

    val duplicates = mutableSetOf<Int>()

    for (number in list) {
        if (list.count { it == number } > 1) {
            duplicates.add(number)
        }
    }

    return duplicates
}

//лямбда с явным типом
val checkTest08: (List<Int>) -> Set<Int> = { list ->
    require(list.isNotEmpty()) { "Упс, список пуст!" }

    val duplicates = mutableSetOf<Int>()

    for (number in list) {
        if (list.count { it == number } > 1) {
            duplicates.add(number)
        }
    }

    duplicates
}

//лямбда без явного типа
val checkTest09 = { list: List<Int> ->
    require(list.isNotEmpty()) { "Упс, список пуст!" }

    val duplicates = mutableSetOf<Int>()

    for (number in list) {
        if (list.count { it == number } > 1) {
            duplicates.add(number)
        }
    }

    duplicates
}