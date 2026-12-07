package lessons.lesson24.homework

fun main() {
    ("Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого " +
            "по пробелу разным цветом").colorizeWords(example1)

    "Hello Kotlin world this is example".colorizeWords(example2)

    ("Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого " +
            "по пробелу разным цветом").colorizeWords(example3)

}

//===Задачи на синтаксис функций высшего порядка.===

//fun имяФункции(
//    параметр1: Тип,
//    параметр2: ТипФункции
//): ТипВозвращаемогоЗначения

//1.Создай функцию, которая:
//a) принимает булево значение
//b) принимает функцию, принимающую строку и ничего не возвращающую
//c) возвращает целое число
fun func(
    example: Boolean,
    action: (String) -> Unit
): Int {
    return 0
}

//2.Создай функцию расширения целого числа, которая:
//a) принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
//b) возвращает список строк
fun Int.func1(
    transform: Int.(String) -> List<String>
): List<String> {
    return this.transform("")
}

//3.Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
//a) принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
//b) возвращает второй дженерик
fun <T, R> T.func2(
    adopt: T.() -> R
): R {
    return this.adopt()
}

//4.Создай функцию, которая:
//a) принимает строку
//b) возвращает функцию, которая ничего не принимает и возвращает строку
fun func3(text: String): () -> String {
    return { text }
}

//5.Создай функцию расширяющую дженерик, которая:
//a) ничего не принимает
//b) возвращает функцию, принимающую строку и возвращающую дженерик
fun <T> T.func4(): (String) -> T {
    return { String -> this }
}

//Задание 6.
//Скопируй набор кодов цвета и функцию окрашивания строки в переданный в неё цвет из набора.
object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

//Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом.
// Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает
// это же слово но уже "в цвете" через функцию colorize.
//Функция colorizeWords должна расширять строку и эту же строку и обрабатывать.
//Напиши несколько функций обработки слов:

fun String.colorizeWords(
    colorRule: (String) -> String
) {
    this.split(" ").forEach {
        println(colorRule(it))
    }
}

//a) цвет слова зависит от его характеристик (для каждой характеристики отдельный цвет):
//-- начинается с большой буквы Colors.RED
//-- длина меньше трёх символов Colors.GREEN
//-- длина больше 6 символов Colors.YELLOW
//-- длина кратна двум Colors.BLUE
//-- для всех прочих отдельный цвет Colors.PURPLE.
val example1 = { word: String ->
    word.colorize(
        when {
            word.first().isUpperCase() -> Colors.RED
            word.length < 3 -> Colors.GREEN
            word.length > 6 -> Colors.YELLOW
            word.length % 2 == 0 -> Colors.BLUE
            else -> Colors.PURPLE
        }
    )
}
//b) цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик.Когда счётчик
// доходит до края списка слов - он обнуляется и начинается заново.

var counter = 0
val colors = listOf(Colors.RED, Colors.BLUE, Colors.GREEN, Colors.PURPLE, Colors.YELLOW, Colors.CYAN)

val example2 = { word: String ->
    if (counter >= colors.size) counter = 0
    word.colorize(colors[counter++])
}

//c) цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик.
var counter1 = 0
var counterFunction: () -> Unit = { counter1++ }

val example3 = { word: String ->
    val coloredWord = word.colorize(colors[counter1])
    counterFunction()
    if (counter1 == colors.size - 1) {
        counterFunction = { counter1-- }
    }
    if (counter1 == 0) {
        counterFunction = { counter1++ }
    }
    coloredWord
}

// Счётчиком управляет функция, находящаяся в изменяемой переменной.
// Сначала это функция с инкрементом счётчика.
// Когда счётчик доходит до края списка цветов, нужно заменить функцию счётчика на функцию с декрементом.
// Когда счётчик доходит до нуля - заменить функцию счётчика на функцию с инкрементом и так далее.

//Создай переменную с длинным текстом (например из этого урока) и вызови у этой переменной функцию colorizeWords
// и передай в неё по очереди каждую из функций, проверь результат в консоли.

