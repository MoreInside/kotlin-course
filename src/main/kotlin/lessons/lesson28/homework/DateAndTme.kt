package lessons.lesson28.homework

import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoField
import java.time.temporal.ChronoUnit
import java.time.temporal.Temporal


//1. Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
fun main() {
    val currentTimeStamp = Instant.now()
    println(currentTimeStamp)

//2. Создай дату своего дня рождения.
    val dayMyBirthday = LocalDate.of(1917, 12, 25)

//3. Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
    val period = Period.between(dayMyBirthday, LocalDate.now())
    println(period.years)

    //4. Создай функцию, которая принимает тип Temporal и выводит форматированное значение
//в зависимости от того, содержит ли аргумент время и часовой пояс.
//Temporal - это общий тип для разных классов даты-времени.
//В форматированном значении нужно выводить часы, минуты, секунды и таймзону,
//если они представлены в переданном объекте.
//Обработай в методе все типы дат, которые знаешь.
//Реализуй два варианта функции - с собственный форматированием и с форматами из ISO коллекции.
    fun printFormatted(arg: Temporal) {
        when (arg) {
            is LocalDate -> "dd-MM-YYYY"
            is LocalTime -> "HH:mm:ss"
            is LocalDateTime -> "dd-MM-YYYY HH:mm:ss"
            is ZonedDateTime -> "dd-MM-YYYY HH:mm:ss z"
            is OffsetDateTime -> "dd-MM-YYYY HH:mm:ss ZZZ"
            else -> throw IllegalArgumentException("Неизвестный тип данных")
        }.let {
            DateTimeFormatter.ofPattern(it).format(arg)
        }.also { println(it) }
    }


//5. Создай объекты дат и / или времени которые мы изучили и по очереди передай их в метод созданный выше.
// Не используй в них метод now()
    val date = LocalDate.of(2024, 12, 25)
    val time = LocalTime.of(18, 30, 45)
    val dateTime = LocalDateTime.of(2024, 12, 25, 18, 30, 45)
    val zonedDateTime = ZonedDateTime.of(
        2024, 12, 25, 18, 30, 45,
        0, ZoneId.of("Europe/Moscow")
    )
    val offsetDateTime = OffsetDateTime.of(
        2024, 12, 25, 18, 30, 45,
        0, ZoneOffset.of("+03:00")
    )

    printFormatted(date)
    printFormatted(time)
    printFormatted(dateTime)
    printFormatted(zonedDateTime)
    printFormatted(offsetDateTime)

//6. Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку,
// определяющую, к какому поколению принадлежит человек родившийся в эту дату: "Бумер"
// для тех, кто родился с 1946 по 1964 год включительно, и "Зумер" для тех, кто родился с 1997 по 2012 год включительно.
// Если дата рождения не попадает ни в один из этих диапазонов, функция должна печатать "Не определено".
// Для сравнения дат используй методы isAfter(otherDate) и isBefore(otherDate) или проверку вхождения в диапазон.
// Объекты с эталонными датами вынеси в приватные поля файла с методом identifyGeneration.
    private val boomerStart = LocalDate.of(1946, 1, 1)
    private val boomerEnd = LocalDate.of(1964, 12, 31)
    private val zoomerStart = LocalDate.of(1997, 1, 1)
    private val zoomerEnd = LocalDate.of(2012, 12, 31)

    fun LocalDate.identifyGeneration() {
        when {
            !this.isBefore(boomerStart) && !this.isAfter(boomerEnd) ->
                println("Бумер")

            !this.isBefore(zoomerStart) && !this.isAfter(zoomerEnd) ->
                println("Зумер")

            else -> println("Не определено")
        }
    }

//7. Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года.
//Создай форматтер, который форматирует дату в месяц и день.
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)

    // Создаём форматтер: месяц и день
    val formatter = DateTimeFormatter.ofPattern("MMMM dd")

//8. Выведи первую отформатированную дату, прибавив к ней 10 дней.
    println(date2023.plusDays(10).format(formatter))

//9. Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
    println(date2024.plusDays(10).format(formatter))

}